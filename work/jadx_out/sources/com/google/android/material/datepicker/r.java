package com.google.android.material.datepicker;

import O.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class r extends BaseAdapter {

    /* renamed from: n, reason: collision with root package name */
    public static final int f16231n = y.c(null).getMaximum(4);

    /* renamed from: k, reason: collision with root package name */
    public final q f16232k;

    /* renamed from: l, reason: collision with root package name */
    public g2.e f16233l;

    /* renamed from: m, reason: collision with root package name */
    public final b f16234m;

    public r(q qVar, b bVar) {
        this.f16232k = qVar;
        this.f16234m = bVar;
        throw null;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i6) {
        q qVar = this.f16232k;
        if (i6 >= qVar.e() && i6 <= b()) {
            int e = (i6 - qVar.e()) + 1;
            Calendar a6 = y.a(qVar.f16224k);
            a6.set(5, e);
            return Long.valueOf(a6.getTimeInMillis());
        }
        return null;
    }

    public final int b() {
        q qVar = this.f16232k;
        return (qVar.e() + qVar.f16228o) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        q qVar = this.f16232k;
        return qVar.e() + qVar.f16228o;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i6) {
        return i6 / this.f16232k.f16227n;
    }

    @Override // android.widget.Adapter
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        String format;
        DateFormat instanceForSkeleton;
        TimeZone timeZone;
        String format2;
        DateFormat instanceForSkeleton2;
        TimeZone timeZone2;
        Context context = viewGroup.getContext();
        if (this.f16233l == null) {
            this.f16233l = new g2.e(context, 20);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) Up.g(viewGroup, R.layout.mtrl_calendar_day, viewGroup, false);
        }
        q qVar = this.f16232k;
        int e = i6 - qVar.e();
        if (e >= 0 && e < qVar.f16228o) {
            int i7 = e + 1;
            textView.setTag(qVar);
            textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(i7)));
            Calendar a6 = y.a(qVar.f16224k);
            a6.set(5, i7);
            long timeInMillis = a6.getTimeInMillis();
            Calendar b2 = y.b();
            b2.set(5, 1);
            Calendar a7 = y.a(b2);
            a7.get(2);
            int i8 = a7.get(1);
            a7.getMaximum(7);
            a7.getActualMaximum(5);
            a7.getTimeInMillis();
            if (qVar.f16226m == i8) {
                Locale locale = Locale.getDefault();
                if (Build.VERSION.SDK_INT >= 24) {
                    instanceForSkeleton2 = DateFormat.getInstanceForSkeleton("MMMEd", locale);
                    timeZone2 = TimeZone.getTimeZone("UTC");
                    instanceForSkeleton2.setTimeZone(timeZone2);
                    format2 = instanceForSkeleton2.format(new Date(timeInMillis));
                } else {
                    java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(0, locale);
                    dateInstance.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
                    format2 = dateInstance.format(new Date(timeInMillis));
                }
                textView.setContentDescription(format2);
            } else {
                Locale locale2 = Locale.getDefault();
                if (Build.VERSION.SDK_INT >= 24) {
                    instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMEd", locale2);
                    timeZone = TimeZone.getTimeZone("UTC");
                    instanceForSkeleton.setTimeZone(timeZone);
                    format = instanceForSkeleton.format(new Date(timeInMillis));
                } else {
                    java.text.DateFormat dateInstance2 = java.text.DateFormat.getDateInstance(0, locale2);
                    dateInstance2.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
                    format = dateInstance2.format(new Date(timeInMillis));
                }
                textView.setContentDescription(format);
            }
            textView.setVisibility(0);
            textView.setEnabled(true);
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
        }
        Long item = getItem(i6);
        if (item == null) {
            return textView;
        }
        long longValue = item.longValue();
        if (textView != null) {
            if (longValue < this.f16234m.f16167m.f16176k) {
                textView.setEnabled(false);
                c cVar = (c) this.f16233l.f21499n;
                cVar.getClass();
                P2.g gVar = new P2.g();
                P2.g gVar2 = new P2.g();
                P2.k kVar = (P2.k) cVar.f16175f;
                gVar.setShapeAppearanceModel(kVar);
                gVar2.setShapeAppearanceModel(kVar);
                gVar.k((ColorStateList) cVar.f16174d);
                gVar.f2426k.f2411j = cVar.f16171a;
                gVar.invalidateSelf();
                P2.f fVar = gVar.f2426k;
                ColorStateList colorStateList = fVar.f2407d;
                ColorStateList colorStateList2 = (ColorStateList) cVar.e;
                if (colorStateList != colorStateList2) {
                    fVar.f2407d = colorStateList2;
                    gVar.onStateChange(gVar.getState());
                }
                ColorStateList colorStateList3 = (ColorStateList) cVar.f16173c;
                textView.setTextColor(colorStateList3);
                RippleDrawable rippleDrawable = new RippleDrawable(colorStateList3.withAlpha(30), gVar, gVar2);
                Rect rect = (Rect) cVar.f16172b;
                InsetDrawable insetDrawable = new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom);
                WeakHashMap weakHashMap = S.f2213a;
                textView.setBackground(insetDrawable);
            } else {
                textView.setEnabled(true);
                throw null;
            }
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
