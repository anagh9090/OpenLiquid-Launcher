package com.luutinhit.launcherios.customsettings;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.support.v4.media.session.i;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.g;

/* loaded from: classes.dex */
public class SettingsItem extends ConstraintLayout {

    /* renamed from: k, reason: collision with root package name */
    public final TextViewCustomFont f20168k;

    /* renamed from: l, reason: collision with root package name */
    public final AppCompatImageView f20169l;

    /* renamed from: m, reason: collision with root package name */
    public final View f20170m;

    public SettingsItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.settings_item, (ViewGroup) this, true);
        TextViewCustomFont textViewCustomFont = (TextViewCustomFont) findViewById(R.id.settings_text);
        this.f20168k = textViewCustomFont;
        this.f20169l = (AppCompatImageView) findViewById(R.id.appCompatImageView2);
        View findViewById = findViewById(R.id.divider_line);
        this.f20170m = findViewById;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f20327z);
            int resourceId = obtainStyledAttributes.getResourceId(1, R.mipmap.ic_launcher);
            if (resourceId > 0) {
                ((AppCompatImageView) findViewById(R.id.settings_icon)).setImageResource(resourceId);
            }
            String string = obtainStyledAttributes.getString(2);
            if (string != null && textViewCustomFont != null) {
                textViewCustomFont.setText(string);
            }
            if (obtainStyledAttributes.getBoolean(0, false) && findViewById != null) {
                findViewById.setVisibility(8);
            }
            obtainStyledAttributes.recycle();
        }
        setClickable(true);
        setFocusable(true);
        setBackgroundResource(R.drawable.item_press_state);
    }

    public void setDarkMode(boolean z5) {
        int i6;
        int i7;
        int i8;
        int i9;
        Context context = getContext();
        if (z5) {
            i6 = R.drawable.item_press_state_dark;
        } else {
            i6 = R.drawable.item_press_state;
        }
        setBackgroundResource(i6);
        TextViewCustomFont textViewCustomFont = this.f20168k;
        if (textViewCustomFont != null) {
            if (z5) {
                i9 = R.color.weather_config_text_primary_dark;
            } else {
                i9 = R.color.weather_config_text_primary_light;
            }
            textViewCustomFont.setTextColor(i.l(context, i9));
        }
        AppCompatImageView appCompatImageView = this.f20169l;
        if (appCompatImageView != null) {
            if (z5) {
                i8 = R.color.weather_config_text_secondary_dark;
            } else {
                i8 = R.color.weather_config_text_secondary_light;
            }
            i.H(appCompatImageView, ColorStateList.valueOf(i.l(context, i8)));
        }
        View view = this.f20170m;
        if (view != null) {
            if (z5) {
                i7 = R.color.weather_config_divider_dark;
            } else {
                i7 = R.color.weather_config_divider_light;
            }
            view.setBackgroundColor(i.l(context, i7));
        }
    }
}
