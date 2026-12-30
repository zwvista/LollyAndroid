package com.zwstudio.lolly.ui.common;

import android.view.View;
import androidx.databinding.BindingAdapter;

public class BindingAdapters {
    @BindingAdapter("android:visibility")
    public static void setVisibility(View view, Boolean value) {
        view.setVisibility(Boolean.TRUE.equals(value) ? View.VISIBLE : View.GONE);
    }

    @BindingAdapter("android:visibility")
    public static void setVisibility(View view, boolean value) {
        view.setVisibility(value ? View.VISIBLE : View.GONE);
    }
}
