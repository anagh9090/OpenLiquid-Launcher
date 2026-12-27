package com.google.android.gms.internal.ads;

import android.text.Layout;

/* renamed from: com.google.android.gms.internal.ads.w2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1376w2 {

    /* renamed from: a, reason: collision with root package name */
    public String f15092a;

    /* renamed from: b, reason: collision with root package name */
    public int f15093b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f15094c;

    /* renamed from: d, reason: collision with root package name */
    public int f15095d;
    public boolean e;

    /* renamed from: k, reason: collision with root package name */
    public float f15100k;

    /* renamed from: l, reason: collision with root package name */
    public String f15101l;

    /* renamed from: o, reason: collision with root package name */
    public Layout.Alignment f15104o;

    /* renamed from: p, reason: collision with root package name */
    public Layout.Alignment f15105p;

    /* renamed from: r, reason: collision with root package name */
    public C1200s2 f15107r;

    /* renamed from: f, reason: collision with root package name */
    public int f15096f = -1;
    public int g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f15097h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f15098i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f15099j = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f15102m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f15103n = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f15106q = -1;

    /* renamed from: s, reason: collision with root package name */
    public float f15108s = Float.MAX_VALUE;

    public final String a() {
        return this.f15101l;
    }

    public final void b(C1376w2 c1376w2) {
        int i6;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (c1376w2 != null) {
            if (!this.f15094c && c1376w2.f15094c) {
                this.f15093b = c1376w2.f15093b;
                this.f15094c = true;
            }
            if (this.f15097h == -1) {
                this.f15097h = c1376w2.f15097h;
            }
            if (this.f15098i == -1) {
                this.f15098i = c1376w2.f15098i;
            }
            if (this.f15092a == null && (str = c1376w2.f15092a) != null) {
                this.f15092a = str;
            }
            if (this.f15096f == -1) {
                this.f15096f = c1376w2.f15096f;
            }
            if (this.g == -1) {
                this.g = c1376w2.g;
            }
            if (this.f15103n == -1) {
                this.f15103n = c1376w2.f15103n;
            }
            if (this.f15104o == null && (alignment2 = c1376w2.f15104o) != null) {
                this.f15104o = alignment2;
            }
            if (this.f15105p == null && (alignment = c1376w2.f15105p) != null) {
                this.f15105p = alignment;
            }
            if (this.f15106q == -1) {
                this.f15106q = c1376w2.f15106q;
            }
            if (this.f15099j == -1) {
                this.f15099j = c1376w2.f15099j;
                this.f15100k = c1376w2.f15100k;
            }
            if (this.f15107r == null) {
                this.f15107r = c1376w2.f15107r;
            }
            if (this.f15108s == Float.MAX_VALUE) {
                this.f15108s = c1376w2.f15108s;
            }
            if (!this.e && c1376w2.e) {
                this.f15095d = c1376w2.f15095d;
                this.e = true;
            }
            if (this.f15102m == -1 && (i6 = c1376w2.f15102m) != -1) {
                this.f15102m = i6;
            }
        }
    }
}
