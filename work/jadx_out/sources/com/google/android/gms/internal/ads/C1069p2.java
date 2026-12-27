package com.google.android.gms.internal.ads;

import android.graphics.Color;

/* renamed from: com.google.android.gms.internal.ads.p2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1069p2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f13497a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13498b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f13499c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f13500d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f13501f;
    public final boolean g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f13502h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f13503i;

    /* renamed from: j, reason: collision with root package name */
    public final int f13504j;

    public C1069p2(String str, int i6, Integer num, Integer num2, float f6, boolean z5, boolean z6, boolean z7, boolean z8, int i7) {
        this.f13497a = str;
        this.f13498b = i6;
        this.f13499c = num;
        this.f13500d = num2;
        this.e = f6;
        this.f13501f = z5;
        this.g = z6;
        this.f13502h = z7;
        this.f13503i = z8;
        this.f13504j = i7;
    }

    public static Integer a(String str) {
        long parseLong;
        boolean z5;
        try {
            if (str.startsWith("&H")) {
                parseLong = Long.parseLong(str.substring(2), 16);
            } else {
                parseLong = Long.parseLong(str);
            }
            if (parseLong <= 4294967295L) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.M(z5);
            return Integer.valueOf(Color.argb(At.q(((parseLong >> 24) & 255) ^ 255), At.q(parseLong & 255), At.q((parseLong >> 8) & 255), At.q((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            AbstractC0821jb.A("Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }

    public static boolean b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            if (parseInt != 1 && parseInt != -1) {
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            AbstractC0821jb.A("Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }
}
