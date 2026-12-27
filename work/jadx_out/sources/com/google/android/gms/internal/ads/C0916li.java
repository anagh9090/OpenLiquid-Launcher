package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.li, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0916li {

    /* renamed from: A, reason: collision with root package name */
    public static final String f12972A;

    /* renamed from: B, reason: collision with root package name */
    public static final String f12973B;

    /* renamed from: C, reason: collision with root package name */
    public static final String f12974C;

    /* renamed from: D, reason: collision with root package name */
    public static final String f12975D;

    /* renamed from: E, reason: collision with root package name */
    public static final String f12976E;

    /* renamed from: F, reason: collision with root package name */
    public static final String f12977F;

    /* renamed from: G, reason: collision with root package name */
    public static final String f12978G;

    /* renamed from: p, reason: collision with root package name */
    public static final String f12979p;

    /* renamed from: q, reason: collision with root package name */
    public static final String f12980q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f12981r;

    /* renamed from: s, reason: collision with root package name */
    public static final String f12982s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f12983t;

    /* renamed from: u, reason: collision with root package name */
    public static final String f12984u;

    /* renamed from: v, reason: collision with root package name */
    public static final String f12985v;

    /* renamed from: w, reason: collision with root package name */
    public static final String f12986w;

    /* renamed from: x, reason: collision with root package name */
    public static final String f12987x;

    /* renamed from: y, reason: collision with root package name */
    public static final String f12988y;

    /* renamed from: z, reason: collision with root package name */
    public static final String f12989z;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f12990a;

    /* renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f12991b;

    /* renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f12992c;

    /* renamed from: d, reason: collision with root package name */
    public final Bitmap f12993d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final int f12994f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final float f12995h;

    /* renamed from: i, reason: collision with root package name */
    public final int f12996i;

    /* renamed from: j, reason: collision with root package name */
    public final float f12997j;

    /* renamed from: k, reason: collision with root package name */
    public final float f12998k;

    /* renamed from: l, reason: collision with root package name */
    public final int f12999l;

    /* renamed from: m, reason: collision with root package name */
    public final float f13000m;

    /* renamed from: n, reason: collision with root package name */
    public final int f13001n;

    /* renamed from: o, reason: collision with root package name */
    public final float f13002o;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i6 = Integer.MIN_VALUE;
        float f6 = -3.4028235E38f;
        new C0916li("", null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, f6, i6, i6, f6, i6, i6, f6, f6, f6, i6, 0.0f);
        f12979p = Integer.toString(0, 36);
        f12980q = Integer.toString(17, 36);
        f12981r = Integer.toString(1, 36);
        f12982s = Integer.toString(2, 36);
        Integer.toString(3, 36);
        f12983t = Integer.toString(18, 36);
        f12984u = Integer.toString(4, 36);
        f12985v = Integer.toString(5, 36);
        f12986w = Integer.toString(6, 36);
        f12987x = Integer.toString(7, 36);
        f12988y = Integer.toString(8, 36);
        f12989z = Integer.toString(9, 36);
        f12972A = Integer.toString(10, 36);
        f12973B = Integer.toString(11, 36);
        f12974C = Integer.toString(12, 36);
        f12975D = Integer.toString(13, 36);
        f12976E = Integer.toString(14, 36);
        f12977F = Integer.toString(15, 36);
        f12978G = Integer.toString(16, 36);
    }

    public /* synthetic */ C0916li(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f6, int i6, int i7, float f7, int i8, int i9, float f8, float f9, float f10, int i10, float f11) {
        boolean z5;
        String str;
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            if (bitmap == null) {
                z5 = true;
            } else {
                z5 = false;
            }
            K.M(z5);
        }
        if (charSequence instanceof Spanned) {
            this.f12990a = SpannedString.valueOf(charSequence);
        } else {
            if (charSequence != null) {
                str = charSequence.toString();
            } else {
                str = null;
            }
            this.f12990a = str;
        }
        this.f12991b = alignment;
        this.f12992c = alignment2;
        this.f12993d = bitmap;
        this.e = f6;
        this.f12994f = i6;
        this.g = i7;
        this.f12995h = f7;
        this.f12996i = i8;
        this.f12997j = f9;
        this.f12998k = f10;
        this.f12999l = i9;
        this.f13000m = f8;
        this.f13001n = i10;
        this.f13002o = f11;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C0916li.class == obj.getClass()) {
                C0916li c0916li = (C0916li) obj;
                if (TextUtils.equals(this.f12990a, c0916li.f12990a) && this.f12991b == c0916li.f12991b && this.f12992c == c0916li.f12992c) {
                    Bitmap bitmap = c0916li.f12993d;
                    Bitmap bitmap2 = this.f12993d;
                    if (bitmap2 == null) {
                        if (bitmap != null) {
                            return false;
                        }
                    } else if (bitmap == null || !bitmap2.sameAs(bitmap)) {
                        return false;
                    }
                    if (this.e == c0916li.e && this.f12994f == c0916li.f12994f && this.g == c0916li.g && this.f12995h == c0916li.f12995h && this.f12996i == c0916li.f12996i && this.f12997j == c0916li.f12997j && this.f12998k == c0916li.f12998k && this.f12999l == c0916li.f12999l && this.f13000m == c0916li.f13000m && this.f13001n == c0916li.f13001n && this.f13002o == c0916li.f13002o) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Float valueOf = Float.valueOf(this.e);
        Integer valueOf2 = Integer.valueOf(this.f12994f);
        Integer valueOf3 = Integer.valueOf(this.g);
        Float valueOf4 = Float.valueOf(this.f12995h);
        Integer valueOf5 = Integer.valueOf(this.f12996i);
        Float valueOf6 = Float.valueOf(this.f12997j);
        Float valueOf7 = Float.valueOf(this.f12998k);
        Integer valueOf8 = Integer.valueOf(this.f12999l);
        Float valueOf9 = Float.valueOf(this.f13000m);
        Integer valueOf10 = Integer.valueOf(this.f13001n);
        Float valueOf11 = Float.valueOf(this.f13002o);
        return Arrays.hashCode(new Object[]{this.f12990a, this.f12991b, this.f12992c, this.f12993d, valueOf, valueOf2, valueOf3, valueOf4, valueOf5, valueOf6, valueOf7, Boolean.FALSE, -16777216, valueOf8, valueOf9, valueOf10, valueOf11});
    }
}
