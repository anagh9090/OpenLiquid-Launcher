package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.ads.a3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0414a3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11292a = 1;

    /* renamed from: b, reason: collision with root package name */
    public int f11293b;

    /* renamed from: c, reason: collision with root package name */
    public int f11294c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11295d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public Object f11296f;

    public C0414a3(int i6) {
        this.f11293b = i6;
        byte[] bArr = new byte[131];
        this.f11296f = bArr;
        bArr[2] = 1;
    }

    public void a() {
        int k5;
        if (this.f11295d) {
            k5 = ((androidx.emoji2.text.e) this.f11296f).g();
        } else {
            k5 = ((androidx.emoji2.text.e) this.f11296f).k();
        }
        this.f11294c = k5;
    }

    public void b(int i6, View view) {
        int l2;
        if (this.f11295d) {
            int b2 = ((androidx.emoji2.text.e) this.f11296f).b(view);
            androidx.emoji2.text.e eVar = (androidx.emoji2.text.e) this.f11296f;
            if (Integer.MIN_VALUE == eVar.f5955a) {
                l2 = 0;
            } else {
                l2 = eVar.l() - eVar.f5955a;
            }
            this.f11294c = l2 + b2;
        } else {
            this.f11294c = ((androidx.emoji2.text.e) this.f11296f).e(view);
        }
        this.f11293b = i6;
    }

    public void c(int i6, View view) {
        int l2;
        androidx.emoji2.text.e eVar = (androidx.emoji2.text.e) this.f11296f;
        if (Integer.MIN_VALUE == eVar.f5955a) {
            l2 = 0;
        } else {
            l2 = eVar.l() - eVar.f5955a;
        }
        if (l2 >= 0) {
            b(i6, view);
            return;
        }
        this.f11293b = i6;
        if (this.f11295d) {
            int g = (((androidx.emoji2.text.e) this.f11296f).g() - l2) - ((androidx.emoji2.text.e) this.f11296f).b(view);
            this.f11294c = ((androidx.emoji2.text.e) this.f11296f).g() - g;
            if (g > 0) {
                int c6 = this.f11294c - ((androidx.emoji2.text.e) this.f11296f).c(view);
                int k5 = ((androidx.emoji2.text.e) this.f11296f).k();
                int min = c6 - (Math.min(((androidx.emoji2.text.e) this.f11296f).e(view) - k5, 0) + k5);
                if (min < 0) {
                    this.f11294c = Math.min(g, -min) + this.f11294c;
                    return;
                }
                return;
            }
            return;
        }
        int e = ((androidx.emoji2.text.e) this.f11296f).e(view);
        int k6 = e - ((androidx.emoji2.text.e) this.f11296f).k();
        this.f11294c = e;
        if (k6 > 0) {
            int g5 = (((androidx.emoji2.text.e) this.f11296f).g() - Math.min(0, (((androidx.emoji2.text.e) this.f11296f).g() - l2) - ((androidx.emoji2.text.e) this.f11296f).b(view))) - (((androidx.emoji2.text.e) this.f11296f).c(view) + e);
            if (g5 < 0) {
                this.f11294c -= Math.min(k6, -g5);
            }
        }
    }

    public void d() {
        this.f11293b = -1;
        this.f11294c = Integer.MIN_VALUE;
        this.f11295d = false;
        this.e = false;
    }

    public void e(byte[] bArr, int i6, int i7) {
        if (!this.f11295d) {
            return;
        }
        int i8 = i7 - i6;
        byte[] bArr2 = (byte[]) this.f11296f;
        int length = bArr2.length;
        int i9 = this.f11294c + i8;
        if (length < i9) {
            this.f11296f = Arrays.copyOf(bArr2, i9 + i9);
        }
        System.arraycopy(bArr, i6, (byte[]) this.f11296f, this.f11294c, i8);
        this.f11294c += i8;
    }

    public void f() {
        this.f11295d = false;
        this.e = false;
    }

    public void g(int i6) {
        boolean z5 = true;
        K.W(!this.f11295d);
        if (i6 != this.f11293b) {
            z5 = false;
        }
        this.f11295d = z5;
        if (z5) {
            this.f11294c = 3;
            this.e = false;
        }
    }

    public boolean h(int i6) {
        if (!this.f11295d) {
            return false;
        }
        this.f11294c -= i6;
        this.f11295d = false;
        this.e = true;
        return true;
    }

    public String toString() {
        switch (this.f11292a) {
            case 1:
                return "AnchorInfo{mPosition=" + this.f11293b + ", mCoordinate=" + this.f11294c + ", mLayoutFromEnd=" + this.f11295d + ", mValid=" + this.e + '}';
            default:
                return super.toString();
        }
    }

    public C0414a3() {
        d();
    }
}
