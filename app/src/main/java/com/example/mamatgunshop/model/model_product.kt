package com.example.mamatgunshop.model

import android.os.Parcel
import android.os.Parcelable

data class model_product(
    var title: String = "",
    var description: String = "",
    var picUrl: ArrayList<String> = ArrayList(),
    var variant: ArrayList<String> = ArrayList(),
    var price: Double = 0.0,
    var numberInCart: Int = 0
): Parcelable{
    constructor(parcel: Parcel) : this(
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.createStringArrayList() as ArrayList<String>,
        parcel.createStringArrayList() as ArrayList<String>,
        parcel.readDouble(),
    )
    override fun describeContents(): Int {
        return 0
    }
    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(title)
        dest.writeString(description)
        dest.writeStringList(picUrl)
        dest.writeStringList(variant)
        dest.writeDouble(price)
    }
    companion object CREATOR : Parcelable.Creator<model_product> {
        override fun createFromParcel(parcel: Parcel): model_product {
            return model_product(parcel)
        }
        override fun newArray(size: Int): Array<model_product?> {
            return arrayOfNulls(size)
        }
    }
}
