package me.rohinee.multifragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import me.rohinee.multifragment.model.DeviceInfo;

public class DetailFragment extends Fragment {

    private static final String ARG_DEVICE_INFO = "device_info";
    private DeviceInfo deviceInfo;

    public static DetailFragment newInstance(DeviceInfo deviceInfo) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putParcelable(ARG_DEVICE_INFO, deviceInfo);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            deviceInfo = getArguments().getParcelable(ARG_DEVICE_INFO);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_detail, container, false);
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

        // Display device info
        if (deviceInfo != null) {
            TextView tvTitle = view.findViewById(R.id.tv_detail_title);
            TextView tvValue = view.findViewById(R.id.tv_detail_value);
            TextView tvDescription = view.findViewById(R.id.tv_detail_description);

            tvTitle.setText(deviceInfo.getTitle());
            tvValue.setText(deviceInfo.getValue());
            tvDescription.setText(deviceInfo.getDescription());
        }
    }
}
