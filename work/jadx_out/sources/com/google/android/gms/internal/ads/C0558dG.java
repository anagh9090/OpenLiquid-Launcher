package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.ads.dG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0558dG extends C0913lf {

    /* renamed from: k, reason: collision with root package name */
    public final boolean f11828k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f11829l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f11830m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f11831n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f11832o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f11833p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f11834q;

    /* renamed from: r, reason: collision with root package name */
    public final SparseArray f11835r;

    /* renamed from: s, reason: collision with root package name */
    public final SparseBooleanArray f11836s;

    public C0558dG() {
        this.f11835r = new SparseArray();
        this.f11836s = new SparseBooleanArray();
        this.f11828k = true;
        this.f11829l = true;
        this.f11830m = true;
        this.f11831n = true;
        this.f11832o = true;
        this.f11833p = true;
        this.f11834q = true;
    }

    public C0558dG(Context context) {
        CaptioningManager captioningManager;
        Point point;
        Display.Mode mode;
        int physicalWidth;
        int physicalHeight;
        Point point2;
        String j6;
        String[] split;
        int i6 = AbstractC1230sp.f14158a;
        if ((i6 >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
            this.f12959h = 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.g = AbstractC1191ru.o(locale.toLanguageTag());
            }
        }
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && AbstractC1230sp.f(context)) {
            if (i6 < 28) {
                j6 = AbstractC1230sp.j("sys.display-size");
            } else {
                j6 = AbstractC1230sp.j("vendor.display-size");
            }
            if (!TextUtils.isEmpty(j6)) {
                try {
                    split = j6.trim().split("x", -1);
                } catch (NumberFormatException unused) {
                }
                if (split.length == 2) {
                    int parseInt = Integer.parseInt(split[0]);
                    int parseInt2 = Integer.parseInt(split[1]);
                    if (parseInt > 0 && parseInt2 > 0) {
                        point2 = new Point(parseInt, parseInt2);
                        int i7 = point2.x;
                        int i8 = point2.y;
                        this.f12954a = i7;
                        this.f12955b = i8;
                        this.f11835r = new SparseArray();
                        this.f11836s = new SparseBooleanArray();
                        this.f11828k = true;
                        this.f11829l = true;
                        this.f11830m = true;
                        this.f11831n = true;
                        this.f11832o = true;
                        this.f11833p = true;
                        this.f11834q = true;
                    }
                }
                AbstractC0821jb.p("Invalid display size: ".concat(String.valueOf(j6)));
            }
            if ("Sony".equals(AbstractC1230sp.f14160c) && AbstractC1230sp.f14161d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                point = new Point(3840, 2160);
                point2 = point;
                int i72 = point2.x;
                int i82 = point2.y;
                this.f12954a = i72;
                this.f12955b = i82;
                this.f11835r = new SparseArray();
                this.f11836s = new SparseBooleanArray();
                this.f11828k = true;
                this.f11829l = true;
                this.f11830m = true;
                this.f11831n = true;
                this.f11832o = true;
                this.f11833p = true;
                this.f11834q = true;
            }
        }
        point = new Point();
        if (i6 >= 23) {
            mode = display.getMode();
            physicalWidth = mode.getPhysicalWidth();
            point.x = physicalWidth;
            physicalHeight = mode.getPhysicalHeight();
            point.y = physicalHeight;
        } else {
            display.getRealSize(point);
        }
        point2 = point;
        int i722 = point2.x;
        int i822 = point2.y;
        this.f12954a = i722;
        this.f12955b = i822;
        this.f11835r = new SparseArray();
        this.f11836s = new SparseBooleanArray();
        this.f11828k = true;
        this.f11829l = true;
        this.f11830m = true;
        this.f11831n = true;
        this.f11832o = true;
        this.f11833p = true;
        this.f11834q = true;
    }

    public /* synthetic */ C0558dG(C0601eG c0601eG) {
        super(c0601eG);
        this.f11828k = c0601eG.f12006k;
        this.f11829l = c0601eG.f12007l;
        this.f11830m = c0601eG.f12008m;
        this.f11831n = c0601eG.f12009n;
        this.f11832o = c0601eG.f12010o;
        this.f11833p = c0601eG.f12011p;
        this.f11834q = c0601eG.f12012q;
        SparseArray sparseArray = new SparseArray();
        int i6 = 0;
        while (true) {
            SparseArray sparseArray2 = c0601eG.f12013r;
            if (i6 < sparseArray2.size()) {
                sparseArray.put(sparseArray2.keyAt(i6), new HashMap((Map) sparseArray2.valueAt(i6)));
                i6++;
            } else {
                this.f11835r = sparseArray;
                this.f11836s = c0601eG.f12014s.clone();
                return;
            }
        }
    }
}
