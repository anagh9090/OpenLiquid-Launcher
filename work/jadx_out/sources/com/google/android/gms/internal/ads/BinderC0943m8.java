package com.google.android.gms.internal.ads;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.internal.ads.m8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0943m8 extends AbstractBinderC1206s8 {

    /* renamed from: s, reason: collision with root package name */
    public static final int f13085s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f13086t;

    /* renamed from: k, reason: collision with root package name */
    public final String f13087k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f13088l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f13089m;

    /* renamed from: n, reason: collision with root package name */
    public final int f13090n;

    /* renamed from: o, reason: collision with root package name */
    public final int f13091o;

    /* renamed from: p, reason: collision with root package name */
    public final int f13092p;

    /* renamed from: q, reason: collision with root package name */
    public final int f13093q;

    /* renamed from: r, reason: collision with root package name */
    public final int f13094r;

    static {
        int rgb = Color.rgb(12, 174, 206);
        f13085s = Color.rgb(204, 204, 204);
        f13086t = rgb;
    }

    public BinderC0943m8(String str, List list, Integer num, Integer num2, Integer num3, int i6, int i7) {
        super("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        int i8;
        int i9;
        int i10;
        this.f13088l = new ArrayList();
        this.f13089m = new ArrayList();
        this.f13087k = str;
        for (int i11 = 0; i11 < list.size(); i11++) {
            BinderC1031o8 binderC1031o8 = (BinderC1031o8) list.get(i11);
            this.f13088l.add(binderC1031o8);
            this.f13089m.add(binderC1031o8);
        }
        if (num != null) {
            i8 = num.intValue();
        } else {
            i8 = f13085s;
        }
        this.f13090n = i8;
        if (num2 != null) {
            i9 = num2.intValue();
        } else {
            i9 = f13086t;
        }
        this.f13091o = i9;
        if (num3 != null) {
            i10 = num3.intValue();
        } else {
            i10 = 12;
        }
        this.f13092p = i10;
        this.f13093q = i6;
        this.f13094r = i7;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1250t8
    public final ArrayList g() {
        return this.f13089m;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC1250t8
    public final String h() {
        return this.f13087k;
    }
}
