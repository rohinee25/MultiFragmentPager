package me.rohinee.multifragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.viewpager2.widget.ViewPager2;
import me.rohinee.multifragment.adapter.DeviceCarouselAdapter;
import me.rohinee.multifragment.model.DeviceInfo;
import me.rohinee.multifragment.util.CarouselPageTransformer;
import me.rohinee.multifragment.util.DeviceInfoManager;
import java.util.List;

public class CarouselFragment extends Fragment implements DeviceCarouselAdapter.OnCarouselItemClickListener {

    private ViewPager2 viewPager;
    private DeviceCarouselAdapter adapter;
    private List<DeviceInfo> deviceInfoList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_carousel, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Set up toolbar
        Toolbar toolbar = view.findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            }
        });

        // Get device information
        DeviceInfoManager deviceInfoManager = new DeviceInfoManager(requireContext());
        deviceInfoList = deviceInfoManager.getAllDeviceInfo();

        // Initialize ViewPager2
        viewPager = view.findViewById(R.id.view_pager);
        
        // Set adapter
        adapter = new DeviceCarouselAdapter(deviceInfoList, this);
        viewPager.setAdapter(adapter);

        // Apply 3D carousel effect
        viewPager.setPageTransformer(new CarouselPageTransformer());
        
        // Set offscreen page limit for smooth scrolling
        viewPager.setOffscreenPageLimit(3);

        // Add page change callback for analytics or tracking
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                // You can add analytics or update UI based on current page
            }
        });

        // Show list button
        Button btnShowList = view.findViewById(R.id.btn_show_list);
        btnShowList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToListView();
            }
        });
    }

    @Override
    public void onCarouselItemClick(DeviceInfo deviceInfo, int position) {
        // Navigate to detail fragment
        navigateToDetail(deviceInfo);
    }

    private void navigateToDetail(DeviceInfo deviceInfo) {
        if (getActivity() != null) {
            DetailFragment detailFragment = DetailFragment.newInstance(deviceInfo);
            
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            transaction.setCustomAnimations(
                R.anim.slide_in_right,
                R.anim.slide_out_left,
                R.anim.slide_in_left,
                R.anim.slide_out_right
            );
            transaction.replace(R.id.fragment_container, detailFragment);
            transaction.addToBackStack(null);
            transaction.commit();
        }
    }

    private void navigateToListView() {
        if (getActivity() != null) {
            DeviceListFragment listFragment = new DeviceListFragment();
            
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            transaction.setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            );
            transaction.replace(R.id.fragment_container, listFragment);
            transaction.commit();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (viewPager != null) {
            viewPager.setAdapter(null);
        }
    }
}
