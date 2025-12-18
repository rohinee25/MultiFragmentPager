package me.rohinee.multifragment.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import me.rohinee.multifragment.R;
import me.rohinee.multifragment.model.DeviceInfo;
import java.util.List;

public class DeviceInfoAdapter extends RecyclerView.Adapter<DeviceInfoAdapter.DeviceInfoViewHolder> {

    private List<DeviceInfo> deviceInfoList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(DeviceInfo deviceInfo);
    }

    public DeviceInfoAdapter(List<DeviceInfo> deviceInfoList, OnItemClickListener listener) {
        this.deviceInfoList = deviceInfoList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public DeviceInfoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_device_info, parent, false);
        return new DeviceInfoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DeviceInfoViewHolder holder, int position) {
        DeviceInfo deviceInfo = deviceInfoList.get(position);
        holder.bind(deviceInfo, listener);
    }

    @Override
    public int getItemCount() {
        return deviceInfoList != null ? deviceInfoList.size() : 0;
    }

    public static class DeviceInfoViewHolder extends RecyclerView.ViewHolder {
        private TextView tvTitle;
        private TextView tvValue;
        private TextView tvDescription;

        public DeviceInfoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvValue = itemView.findViewById(R.id.tv_value);
            tvDescription = itemView.findViewById(R.id.tv_description);
        }

        public void bind(final DeviceInfo deviceInfo, final OnItemClickListener listener) {
            tvTitle.setText(deviceInfo.getTitle());
            tvValue.setText(deviceInfo.getValue());
            tvDescription.setText(deviceInfo.getDescription());

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        listener.onItemClick(deviceInfo);
                    }
                }
            });
        }
    }
}
