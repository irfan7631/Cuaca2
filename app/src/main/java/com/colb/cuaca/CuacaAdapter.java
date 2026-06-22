package com.colb.cuaca;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CuacaAdapter extends RecyclerView.Adapter<CuacaViewHolder> {

    public CuacaAdapter(RootModel _rootModel) {
        this._listModel = _rootModel.getListModelList();
        this._rootModel = _rootModel;
    }

    private List<ListModel> _listModel;
    private RootModel _rootModel;

    @NonNull
    @Override
    public CuacaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View view = inflater.inflate(R.layout.list_cuaca, parent, false);
        return new CuacaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CuacaViewHolder holder, int position) {
        ListModel lm = _listModel.get(position);
        WeatherModel wm = lm.getWeatherModelList().get(0);
        MainModel mm = lm.getMainModel();
        String suhu = formatNumber(toCelcius(mm.getTemp_min()), "###.##") + "°C - " +
                formatNumber(toCelcius(mm.getTemp_max()), "###.##") + "°C";
        String iconUrl = "https://openweathermap.org/img/wn/" + wm.getIcon() + "@2x.png";

        Picasso.with(holder.itemView.getContext()).load(iconUrl).into(holder.cuacaImageView);

        String tanggalWaktuWib = formatWib(lm.getDt_txt());

        holder.namaTextView.setText(wm.getMain());
        holder.deskripsiTextView.setText(wm.getDescription());
        holder.tglWaktuTextView.setText(tanggalWaktuWib);
        holder.suhuTextView.setText(suhu);
    }


    private double toCelcius(double kelvin){
        return kelvin - 272.15;
    }

    private String formatNumber(double number, String format)
    {
        DecimalFormat decimalFormat = new DecimalFormat(format);
        return decimalFormat.format(number);
    }

    @Override
    public int getItemCount() {
        return (_listModel != null) ? _listModel.size() : 0;
    }

    private String formatWib(String tanggalWaktuGmtString) {
        Log.d("tw*", "Waktu GMT : " + tanggalWaktuGmtString);

        Date tanggalWaktuGmt = null;
        SimpleDateFormat sdf =
                new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

        try {
            tanggalWaktuGmt = sdf.parse(tanggalWaktuGmtString);
        } catch (ParseException e) {
            Log.e("tw*", e.getMessage());
            return "";
        }

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(tanggalWaktuGmt);

        // GMT ke WIB (+7 jam)
        calendar.add(Calendar.HOUR_OF_DAY, 7);

        Date tanggalWaktuWib = calendar.getTime();

        String tanggalWaktuWibString = sdf.format(tanggalWaktuWib);
        tanggalWaktuWibString =
                tanggalWaktuWibString.replace("00:00", "00 WIB");

        Log.d("tw*", "Tanggal Waktu Indonesia Barat : "
                + tanggalWaktuWibString);

        return tanggalWaktuWibString;
    }
}