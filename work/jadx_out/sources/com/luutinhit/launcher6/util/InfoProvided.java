package com.luutinhit.launcher6.util;

import C3.b;
import android.content.Context;
import android.support.v4.media.session.i;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.renderscript.R;
import com.luutinhit.weather.network.n;
import m.P;
import w3.m0;

/* loaded from: classes.dex */
public class InfoProvided extends P {

    /* renamed from: q, reason: collision with root package name */
    public String f19247q;

    public InfoProvided(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setTypeface(m0.a(context, "fonts/TextLight.otf"));
        setGravity(17);
        setClickable(true);
        setFocusable(true);
        setMaxLines(2);
        setEllipsize(TextUtils.TruncateAt.END);
        setTextColor(i.l(context, R.color.weather_info_provided_text));
        setLinkTextColor(i.l(context, R.color.weather_info_provided_link));
        setShadowLayer(4.0f, 1.0f, 1.0f, i.l(context, R.color.weather_info_provided_shadow));
        setTextSize(0, getResources().getDimension(R.dimen.weather_info_provided_text_size));
        setOnClickListener(new b(16, this));
        setWeatherProvider(n.f20988x);
    }

    public void setWeatherProvider(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            this.f19247q = null;
            setVisibility(8);
            return;
        }
        if ("open_weather".equals(str)) {
            str2 = "open_weather";
        } else {
            str2 = "visual_crossing";
        }
        if (str2.equals(this.f19247q) && getVisibility() == 0) {
            return;
        }
        this.f19247q = str2;
        if ("open_weather".equals(str2)) {
            setText(R.string.weather_infomation_provided);
        } else {
            setText(R.string.weather_info_provided_visual_crossing);
        }
        setVisibility(0);
    }
}
