package me.rohinee.multifragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import me.rohinee.multifragment.adapter.DeviceInfoAdapter;
import me.rohinee.multifragment.model.DeviceInfo;
import me.rohinee.multifragment.util.DeviceInfoManager;
import java.util.List;

public class DeviceListFragment extends Fragment implements DeviceInfoAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private DeviceInfoAdapter adapter;
    private List<DeviceInfo> deviceInfoList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_device_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Initialize RecyclerView
        recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setHasFixedSize(true);

        // Get device information
        DeviceInfoManager deviceInfoManager = new DeviceInfoManager(requireContext());
        deviceInfoList = deviceInfoManager.getAllDeviceInfo();

        // Set up adapter
        adapter = new DeviceInfoAdapter(deviceInfoList, this);
        recyclerView.setAdapter(adapter);

        // Show carousel button
        Button btnShowCarousel = view.findViewById(R.id.btn_show_carousel);
        btnShowCarousel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToCarousel();
            }
        });
    }

    @Override
    public void onItemClick(DeviceInfo deviceInfo) {
        // Navigate to DetailFragment with device info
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

    private void navigateToCarousel() {
        if (getActivity() != null) {
            CarouselFragment carouselFragment = new CarouselFragment();
            
            FragmentTransaction transaction = getActivity().getSupportFragmentManager().beginTransaction();
            transaction.setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            );
            transaction.replace(R.id.fragment_container, carouselFragment);
            transaction.commit();
        }
    }
}
