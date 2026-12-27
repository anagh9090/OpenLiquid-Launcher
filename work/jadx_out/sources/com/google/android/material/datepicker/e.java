package com.google.android.material.datepicker;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes.dex */
public final class e extends BaseAdapter {

    /* renamed from: n, reason: collision with root package name */
    public static final int f16177n;

    /* renamed from: k, reason: collision with root package name */
    public final Calendar f16178k;

    /* renamed from: l, reason: collision with root package name */
    public final int f16179l;

    /* renamed from: m, reason: collision with root package name */
    public final int f16180m;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 26) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        f16177n = i6;
    }

    public e() {
        Calendar c6 = y.c(null);
        this.f16178k = c6;
        this.f16179l = c6.getMaximum(7);
        this.f16180m = c6.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f16179l;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i6) {
        int i7 = this.f16179l;
        if (i6 >= i7) {
            return null;
        }
        int i8 = i6 + this.f16180m;
        if (i8 > i7) {
            i8 -= i7;
        }
        return Integer.valueOf(i8);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i6) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) Up.g(viewGroup, R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        int i7 = i6 + this.f16180m;
        int i8 = this.f16179l;
        if (i7 > i8) {
            i7 -= i8;
        }
        Calendar calendar = this.f16178k;
        calendar.set(7, i7);
        textView.setText(calendar.getDisplayName(7, f16177n, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }
}
