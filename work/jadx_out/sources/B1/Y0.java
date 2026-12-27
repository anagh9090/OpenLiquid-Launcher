package B1;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import u1.C2149e;

/* loaded from: classes.dex */
public final class Y0 extends X1.a {
    public static final Parcelable.Creator<Y0> CREATOR = new C0022i0(8);

    /* renamed from: k, reason: collision with root package name */
    public final String f363k;

    /* renamed from: l, reason: collision with root package name */
    public final int f364l;

    /* renamed from: m, reason: collision with root package name */
    public final int f365m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f366n;

    /* renamed from: o, reason: collision with root package name */
    public final int f367o;

    /* renamed from: p, reason: collision with root package name */
    public final int f368p;

    /* renamed from: q, reason: collision with root package name */
    public final Y0[] f369q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f370r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f371s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f372t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f373u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f374v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f375w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f376x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f377y;

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Y0(Context context, C2149e[] c2149eArr) {
        int i6;
        int i7;
        String str;
        int i8;
        double d6;
        C2149e c2149e = c2149eArr[0];
        this.f366n = false;
        int i9 = c2149e.f24268a;
        int i10 = c2149e.f24269b;
        boolean z5 = i9 == -3 && i10 == -4;
        this.f371s = z5;
        this.f375w = false;
        boolean z6 = c2149e.f24271d;
        this.f376x = z6;
        boolean z7 = c2149e.f24272f;
        this.f377y = z7;
        if (z5) {
            C2149e c2149e2 = C2149e.f24265h;
            this.f367o = c2149e2.f24268a;
            i10 = c2149e2.f24269b;
            this.f364l = i10;
        } else if (z6) {
            this.f367o = i9;
            i10 = c2149e.e;
            this.f364l = i10;
        } else if (z7) {
            this.f367o = i9;
            i10 = c2149e.g;
            this.f364l = i10;
        } else {
            this.f367o = i9;
            this.f364l = i10;
        }
        boolean z8 = this.f367o == -1;
        boolean z9 = i10 == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z8) {
            E1.f fVar = C0035p.f435f.f436a;
            if (context.getResources().getConfiguration().orientation == 2) {
                if (((int) (r12.heightPixels / context.getResources().getDisplayMetrics().density)) < 600) {
                    DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics2);
                        int i11 = displayMetrics2.heightPixels;
                        int i12 = displayMetrics2.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics2);
                        int i13 = displayMetrics2.heightPixels;
                        int i14 = displayMetrics2.widthPixels;
                        if (i13 == i11 && i14 == i12) {
                            int i15 = displayMetrics.widthPixels;
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
                            i8 = i15 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                            this.f368p = i8;
                            d6 = i8 / displayMetrics.density;
                            i6 = (int) d6;
                            if (d6 - i6 >= 0.01d) {
                                i6++;
                            }
                        }
                    }
                }
            }
            i8 = displayMetrics.widthPixels;
            this.f368p = i8;
            d6 = i8 / displayMetrics.density;
            i6 = (int) d6;
            if (d6 - i6 >= 0.01d) {
            }
        } else {
            i6 = this.f367o;
            E1.f fVar2 = C0035p.f435f.f436a;
            this.f368p = E1.f.k(displayMetrics, i6);
        }
        if (z9) {
            int i16 = (int) (displayMetrics.heightPixels / displayMetrics.density);
            i7 = i16 <= 400 ? 32 : i16 <= 720 ? 50 : 90;
        } else {
            i7 = this.f364l;
        }
        E1.f fVar3 = C0035p.f435f.f436a;
        this.f365m = E1.f.k(displayMetrics, i7);
        if (z8 || z9) {
            this.f363k = i6 + "x" + i7 + "_as";
        } else {
            if (z6 || z7) {
                str = this.f367o + "x" + this.f364l + "_as";
            } else if (z5) {
                str = "320x50_mb";
            } else {
                this.f363k = c2149e.f24270c;
            }
            this.f363k = str;
        }
        int length = c2149eArr.length;
        if (length > 1) {
            this.f369q = new Y0[length];
            for (int i17 = 0; i17 < c2149eArr.length; i17++) {
                this.f369q[i17] = new Y0(context, c2149eArr[i17]);
            }
        } else {
            this.f369q = null;
        }
        this.f370r = false;
        this.f372t = false;
    }

    public static Y0 b() {
        return new Y0("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false);
    }

    public static Y0 c() {
        return new Y0("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int b02 = android.support.v4.media.session.i.b0(parcel, 20293);
        android.support.v4.media.session.i.W(parcel, 2, this.f363k);
        android.support.v4.media.session.i.f0(parcel, 3, 4);
        parcel.writeInt(this.f364l);
        android.support.v4.media.session.i.f0(parcel, 4, 4);
        parcel.writeInt(this.f365m);
        android.support.v4.media.session.i.f0(parcel, 5, 4);
        parcel.writeInt(this.f366n ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 6, 4);
        parcel.writeInt(this.f367o);
        android.support.v4.media.session.i.f0(parcel, 7, 4);
        parcel.writeInt(this.f368p);
        android.support.v4.media.session.i.Z(parcel, 8, this.f369q, i6);
        android.support.v4.media.session.i.f0(parcel, 9, 4);
        parcel.writeInt(this.f370r ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 10, 4);
        parcel.writeInt(this.f371s ? 1 : 0);
        boolean z5 = this.f372t;
        android.support.v4.media.session.i.f0(parcel, 11, 4);
        parcel.writeInt(z5 ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 12, 4);
        parcel.writeInt(this.f373u ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 13, 4);
        parcel.writeInt(this.f374v ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 14, 4);
        parcel.writeInt(this.f375w ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 15, 4);
        parcel.writeInt(this.f376x ? 1 : 0);
        android.support.v4.media.session.i.f0(parcel, 16, 4);
        parcel.writeInt(this.f377y ? 1 : 0);
        android.support.v4.media.session.i.d0(parcel, b02);
    }

    public Y0(String str, int i6, int i7, boolean z5, int i8, int i9, Y0[] y0Arr, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f363k = str;
        this.f364l = i6;
        this.f365m = i7;
        this.f366n = z5;
        this.f367o = i8;
        this.f368p = i9;
        this.f369q = y0Arr;
        this.f370r = z6;
        this.f371s = z7;
        this.f372t = z8;
        this.f373u = z9;
        this.f374v = z10;
        this.f375w = z11;
        this.f376x = z12;
        this.f377y = z13;
    }

    public Y0() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
    }

    public Y0(Context context, C2149e c2149e) {
        this(context, new C2149e[]{c2149e});
    }
}
