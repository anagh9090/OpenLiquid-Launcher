package com.luutinhit.launcher6;

import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Up;

/* loaded from: classes.dex */
public final class L extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public int f17099a;

    /* renamed from: b, reason: collision with root package name */
    public int f17100b;

    /* renamed from: c, reason: collision with root package name */
    public int f17101c;

    /* renamed from: d, reason: collision with root package name */
    public int f17102d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public int f17103f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f17104h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f17105i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f17106j;

    /* renamed from: k, reason: collision with root package name */
    public int f17107k;

    /* renamed from: l, reason: collision with root package name */
    public int f17108l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f17109m;

    public L(int i6, int i7, int i8, int i9) {
        super(-1, -1);
        this.f17104h = true;
        this.f17105i = false;
        this.f17106j = true;
        this.f17099a = i6;
        this.f17100b = i7;
        this.f17103f = i8;
        this.g = i9;
    }

    public final void a(int i6, int i7, int i8, boolean z5) {
        int i9;
        int i10;
        if (this.f17104h) {
            int i11 = this.f17103f;
            int i12 = this.g;
            boolean z6 = this.e;
            if (z6) {
                i9 = this.f17101c;
            } else {
                i9 = this.f17099a;
            }
            if (z6) {
                i10 = this.f17102d;
            } else {
                i10 = this.f17100b;
            }
            if (z5) {
                i9 = (i8 - i9) - i11;
            }
            int i13 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            ((ViewGroup.MarginLayoutParams) this).width = ((i11 * i6) - i13) - ((ViewGroup.MarginLayoutParams) this).rightMargin;
            int i14 = ((ViewGroup.MarginLayoutParams) this).topMargin;
            ((ViewGroup.MarginLayoutParams) this).height = ((i12 * i7) - i14) - ((ViewGroup.MarginLayoutParams) this).bottomMargin;
            this.f17107k = (i6 * i9) + i13;
            this.f17108l = (i7 * i10) + i14;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f17099a);
        sb.append(", ");
        return Up.p(sb, this.f17100b, ")");
    }
}
