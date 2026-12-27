package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.format.DateUtils;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes.dex */
public final class q implements Comparable, Parcelable {
    public static final Parcelable.Creator<q> CREATOR = new android.support.v4.media.session.h(14);

    /* renamed from: k, reason: collision with root package name */
    public final Calendar f16224k;

    /* renamed from: l, reason: collision with root package name */
    public final int f16225l;

    /* renamed from: m, reason: collision with root package name */
    public final int f16226m;

    /* renamed from: n, reason: collision with root package name */
    public final int f16227n;

    /* renamed from: o, reason: collision with root package name */
    public final int f16228o;

    /* renamed from: p, reason: collision with root package name */
    public final long f16229p;

    /* renamed from: q, reason: collision with root package name */
    public String f16230q;

    public q(Calendar calendar) {
        calendar.set(5, 1);
        Calendar a6 = y.a(calendar);
        this.f16224k = a6;
        this.f16225l = a6.get(2);
        this.f16226m = a6.get(1);
        this.f16227n = a6.getMaximum(7);
        this.f16228o = a6.getActualMaximum(5);
        this.f16229p = a6.getTimeInMillis();
    }

    public static q c(int i6, int i7) {
        Calendar c6 = y.c(null);
        c6.set(1, i6);
        c6.set(2, i7);
        return new q(c6);
    }

    public static q d(long j6) {
        Calendar c6 = y.c(null);
        c6.setTimeInMillis(j6);
        return new q(c6);
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final int compareTo(q qVar) {
        return this.f16224k.compareTo(qVar.f16224k);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int e() {
        Calendar calendar = this.f16224k;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        if (firstDayOfWeek < 0) {
            return firstDayOfWeek + this.f16227n;
        }
        return firstDayOfWeek;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (this.f16225l == qVar.f16225l && this.f16226m == qVar.f16226m) {
            return true;
        }
        return false;
    }

    public final String f() {
        if (this.f16230q == null) {
            this.f16230q = DateUtils.formatDateTime(null, this.f16224k.getTimeInMillis(), 8228);
        }
        return this.f16230q;
    }

    public final int g(q qVar) {
        if (this.f16224k instanceof GregorianCalendar) {
            return (qVar.f16225l - this.f16225l) + ((qVar.f16226m - this.f16226m) * 12);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f16225l), Integer.valueOf(this.f16226m)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f16226m);
        parcel.writeInt(this.f16225l);
    }
}
