package com.colb.cuaca;

import com.google.gson.annotations.SerializedName;

import java.util.List;

public class RootModel {
    public RootModel() {
    }

    public List<ListModel> getListModelList() {
        return listModelList;
    }

    public void setListModelList(List<ListModel> listModelList) {
        this.listModelList = listModelList;
    }

    public CityModel getCityModel() {
        return cityModel;
    }

    public void setCityModel(CityModel cityModel) {
        this.cityModel = cityModel;
    }

    @SerializedName("list")
    private List<ListModel> listModelList;
    @SerializedName("city")
    private CityModel cityModel;
}