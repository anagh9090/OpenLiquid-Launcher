package com.luutinhit.launcher6.widget.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import c2.a;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import w3.m0;

/* loaded from: classes.dex */
public class TimeView extends View {

    /* renamed from: k, reason: collision with root package name */
    public final Context f19584k;

    /* renamed from: l, reason: collision with root package name */
    public final Paint f19585l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint f19586m;

    /* renamed from: n, reason: collision with root package name */
    public final SimpleDateFormat f19587n;

    /* renamed from: o, reason: collision with root package name */
    public final SimpleDateFormat f19588o;

    /* renamed from: p, reason: collision with root package name */
    public final Date f19589p;

    /* renamed from: q, reason: collision with root package name */
    public final Rect f19590q;

    /* renamed from: r, reason: collision with root package name */
    public Boolean f19591r;

    public TimeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.f19585l = paint;
        Paint paint2 = new Paint(1);
        this.f19586m = paint2;
        this.f19589p = new Date();
        this.f19590q = new Rect();
        this.f19591r = null;
        this.f19584k = context;
        Locale locale = a.s(getResources().getConfiguration()).f1805a.get();
        locale = locale == null ? Locale.ENGLISH : locale;
        this.f19587n = new SimpleDateFormat("HH:mm", locale);
        if ("vi".equals(locale.getLanguage())) {
            this.f19588o = new SimpleDateFormat("EEEE, d MMMM", locale);
        } else {
            this.f19588o = new SimpleDateFormat("EEEE, MMMM d", locale);
        }
        Typeface a6 = m0.a(context, "fonts/TextLight.otf");
        paint.setColor(-1);
        paint.setTypeface(a6);
        paint2.setColor(-1);
        paint2.setTypeface(a6);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean is24HourFormat;
        Boolean bool;
        String str;
        SimpleDateFormat simpleDateFormat = this.f19587n;
        try {
            is24HourFormat = DateFormat.is24HourFormat(this.f19584k);
            bool = this.f19591r;
        } catch (Throwable th) {
            th.getMessage();
        }
        if (bool != null) {
            if (bool.booleanValue() != is24HourFormat) {
            }
            int width = getWidth();
            int height = getHeight();
            Paint paint = this.f19585l;
            paint.setTextSize((height * 3) / 4.0f);
            Paint paint2 = this.f19586m;
            paint2.setTextSize(height / 5.0f);
            Date date = this.f19589p;
            date.setTime(System.currentTimeMillis());
            String format = simpleDateFormat.format(date);
            String format2 = this.f19588o.format(date);
            Rect rect = this.f19590q;
            rect.setEmpty();
            paint.getTextBounds(format, 0, format.length(), rect);
            canvas.drawText(format, (width - rect.width()) - 20, rect.height() + 1, paint);
            rect.setEmpty();
            paint2.getTextBounds(format2, 0, format2.length(), rect);
            canvas.drawText(format2, (width - rect.width()) - 20, (height - rect.bottom) - 1, paint2);
        }
        this.f19591r = Boolean.valueOf(is24HourFormat);
        if (is24HourFormat) {
            str = "HH:mm";
        } else {
            str = "h:mm";
        }
        simpleDateFormat.applyPattern(str);
        int width2 = getWidth();
        int height2 = getHeight();
        Paint paint3 = this.f19585l;
        paint3.setTextSize((height2 * 3) / 4.0f);
        Paint paint22 = this.f19586m;
        paint22.setTextSize(height2 / 5.0f);
        Date date2 = this.f19589p;
        date2.setTime(System.currentTimeMillis());
        String format3 = simpleDateFormat.format(date2);
        String format22 = this.f19588o.format(date2);
        Rect rect2 = this.f19590q;
        rect2.setEmpty();
        paint3.getTextBounds(format3, 0, format3.length(), rect2);
        canvas.drawText(format3, (width2 - rect2.width()) - 20, rect2.height() + 1, paint3);
        rect2.setEmpty();
        paint22.getTextBounds(format22, 0, format22.length(), rect2);
        canvas.drawText(format22, (width2 - rect2.width()) - 20, (height2 - rect2.bottom) - 1, paint22);
    }
}
