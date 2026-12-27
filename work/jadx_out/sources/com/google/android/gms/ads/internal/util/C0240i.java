package com.google.android.gms.ads.internal.util;

import B1.E0;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0192i;
import com.google.android.gms.internal.ads.AbstractC0257Bd;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0250Ad;
import com.google.android.gms.internal.ads.Ml;
import com.google.android.gms.internal.ads.Pl;
import com.google.android.gms.internal.ads.Up;
import com.google.android.gms.internal.ads.Xs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.ads.internal.util.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0240i {

    /* renamed from: a, reason: collision with root package name */
    public final Context f7030a;

    /* renamed from: b, reason: collision with root package name */
    public final Pl f7031b;

    /* renamed from: c, reason: collision with root package name */
    public String f7032c;

    /* renamed from: d, reason: collision with root package name */
    public String f7033d;
    public String e;

    /* renamed from: f, reason: collision with root package name */
    public String f7034f;

    /* renamed from: h, reason: collision with root package name */
    public final int f7035h;

    /* renamed from: i, reason: collision with root package name */
    public PointF f7036i;

    /* renamed from: j, reason: collision with root package name */
    public PointF f7037j;

    /* renamed from: k, reason: collision with root package name */
    public final Xs f7038k;
    public int g = 0;

    /* renamed from: l, reason: collision with root package name */
    public final RunnableC0233b f7039l = new RunnableC0233b(this, 2);

    public C0240i(Context context) {
        this.f7030a = context;
        this.f7035h = ViewConfiguration.get(context).getScaledTouchSlop();
        A1.r rVar = A1.r.f67A;
        rVar.f83r.e();
        this.f7038k = (Xs) rVar.f83r.f863d;
        this.f7031b = (Pl) rVar.f78m.g;
    }

    public static final int e(String str, ArrayList arrayList, boolean z5) {
        if (!z5) {
            return -1;
        }
        arrayList.add(str);
        return arrayList.size() - 1;
    }

    public final void a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int historySize = motionEvent.getHistorySize();
        int pointerCount = motionEvent.getPointerCount();
        if (actionMasked == 0) {
            this.g = 0;
            this.f7036i = new PointF(motionEvent.getX(0), motionEvent.getY(0));
            return;
        }
        int i6 = this.g;
        if (i6 != -1) {
            RunnableC0233b runnableC0233b = this.f7039l;
            Xs xs = this.f7038k;
            if (i6 == 0) {
                if (actionMasked == 5) {
                    this.g = 5;
                    this.f7037j = new PointF(motionEvent.getX(1), motionEvent.getY(1));
                    xs.postDelayed(runnableC0233b, ((Long) B1.r.f441d.f444c.a(AbstractC1293u7.f14599g4)).longValue());
                    return;
                }
                return;
            }
            if (i6 == 5) {
                if (pointerCount == 2) {
                    if (actionMasked == 2) {
                        boolean z5 = false;
                        for (int i7 = 0; i7 < historySize; i7++) {
                            z5 |= !d(motionEvent.getHistoricalX(0, i7), motionEvent.getHistoricalY(0, i7), motionEvent.getHistoricalX(1, i7), motionEvent.getHistoricalY(1, i7));
                        }
                        if (d(motionEvent.getX(), motionEvent.getY(), motionEvent.getX(1), motionEvent.getY(1)) && !z5) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                this.g = -1;
                xs.removeCallbacks(runnableC0233b);
            }
        }
    }

    public final void b() {
        String str;
        Context context = this.f7030a;
        try {
            if (!(context instanceof Activity)) {
                E1.k.g("Can not create dialog without Activity Context");
                return;
            }
            A1.r rVar = A1.r.f67A;
            E0 e02 = rVar.f78m;
            synchronized (e02.f309a) {
                str = (String) e02.e;
            }
            String str2 = "Creative preview (enabled)";
            if (true == TextUtils.isEmpty(str)) {
                str2 = "Creative preview";
            }
            String str3 = "Troubleshooting (enabled)";
            if (true != rVar.f78m.k()) {
                str3 = "Troubleshooting";
            }
            ArrayList arrayList = new ArrayList();
            final int e = e("Ad information", arrayList, true);
            final int e4 = e(str2, arrayList, true);
            final int e6 = e(str3, arrayList, true);
            boolean booleanValue = ((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.n8)).booleanValue();
            final int e7 = e("Open ad inspector", arrayList, booleanValue);
            final int e8 = e("Ad inspector settings", arrayList, booleanValue);
            AlertDialog.Builder i6 = J.i(context);
            i6.setTitle("Select a debug mode").setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.f
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v3, types: [android.content.DialogInterface$OnClickListener, java.lang.Object] */
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i7) {
                    final C0240i c0240i = C0240i.this;
                    c0240i.getClass();
                    if (i7 == e) {
                        Context context2 = c0240i.f7030a;
                        if (!(context2 instanceof Activity)) {
                            E1.k.g("Can not create dialog without Activity Context");
                            return;
                        }
                        String str4 = c0240i.f7032c;
                        final String str5 = "No debug information";
                        if (!TextUtils.isEmpty(str4)) {
                            Uri build = new Uri.Builder().encodedQuery(str4.replaceAll("\\+", "%20")).build();
                            StringBuilder sb = new StringBuilder();
                            J j6 = A1.r.f67A.f70c;
                            HashMap l2 = J.l(build);
                            for (String str6 : l2.keySet()) {
                                sb.append(str6);
                                sb.append(" = ");
                                sb.append((String) l2.get(str6));
                                sb.append("\n\n");
                            }
                            String trim = sb.toString().trim();
                            if (!TextUtils.isEmpty(trim)) {
                                str5 = trim;
                            }
                        }
                        J j7 = A1.r.f67A.f70c;
                        AlertDialog.Builder i8 = J.i(context2);
                        i8.setMessage(str5);
                        i8.setTitle("Ad Information");
                        i8.setPositiveButton("Share", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.d
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface2, int i9) {
                                C0240i c0240i2 = C0240i.this;
                                c0240i2.getClass();
                                J j8 = A1.r.f67A.f70c;
                                J.p(c0240i2.f7030a, Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str5), "Share via"));
                            }
                        });
                        i8.setNegativeButton("Close", (DialogInterface.OnClickListener) new Object());
                        i8.create().show();
                        return;
                    }
                    if (i7 == e4) {
                        E1.k.d("Debug mode [Creative Preview] selected.");
                        AbstractC0257Bd.f7309a.execute(new RunnableC0233b(c0240i, 3));
                        return;
                    }
                    if (i7 == e6) {
                        E1.k.d("Debug mode [Troubleshooting] selected.");
                        AbstractC0257Bd.f7309a.execute(new RunnableC0233b(c0240i, 1));
                        return;
                    }
                    int i9 = e7;
                    Pl pl = c0240i.f7031b;
                    if (i7 == i9) {
                        final C0250Ad c0250Ad = AbstractC0257Bd.e;
                        C0250Ad c0250Ad2 = AbstractC0257Bd.f7309a;
                        if (pl.f()) {
                            c0250Ad.execute(new RunnableC0233b(c0240i, 6));
                            return;
                        } else {
                            final int i10 = 0;
                            c0250Ad2.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i10) {
                                        case 0:
                                            C0240i c0240i2 = c0240i;
                                            c0240i2.getClass();
                                            A1.r rVar2 = A1.r.f67A;
                                            E0 e03 = rVar2.f78m;
                                            String str7 = c0240i2.f7033d;
                                            String str8 = c0240i2.e;
                                            Context context3 = c0240i2.f7030a;
                                            if (!e03.i(context3, str7, str8)) {
                                                rVar2.f78m.c(context3, c0240i2.f7033d, c0240i2.e);
                                                return;
                                            } else {
                                                c0250Ad.execute(new RunnableC0233b(c0240i2, 4));
                                                return;
                                            }
                                        default:
                                            C0240i c0240i3 = c0240i;
                                            c0240i3.getClass();
                                            A1.r rVar3 = A1.r.f67A;
                                            E0 e04 = rVar3.f78m;
                                            String str9 = c0240i3.f7033d;
                                            String str10 = c0240i3.e;
                                            Context context4 = c0240i3.f7030a;
                                            if (!e04.i(context4, str9, str10)) {
                                                rVar3.f78m.c(context4, c0240i3.f7033d, c0240i3.e);
                                                return;
                                            } else {
                                                c0250Ad.execute(new RunnableC0233b(c0240i3, 5));
                                                return;
                                            }
                                    }
                                }
                            });
                            return;
                        }
                    }
                    if (i7 == e8) {
                        final C0250Ad c0250Ad3 = AbstractC0257Bd.e;
                        C0250Ad c0250Ad4 = AbstractC0257Bd.f7309a;
                        if (pl.f()) {
                            c0250Ad3.execute(new RunnableC0233b(c0240i, 0));
                        } else {
                            final int i11 = 1;
                            c0250Ad4.execute(new Runnable() { // from class: com.google.android.gms.ads.internal.util.c
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i11) {
                                        case 0:
                                            C0240i c0240i2 = c0240i;
                                            c0240i2.getClass();
                                            A1.r rVar2 = A1.r.f67A;
                                            E0 e03 = rVar2.f78m;
                                            String str7 = c0240i2.f7033d;
                                            String str8 = c0240i2.e;
                                            Context context3 = c0240i2.f7030a;
                                            if (!e03.i(context3, str7, str8)) {
                                                rVar2.f78m.c(context3, c0240i2.f7033d, c0240i2.e);
                                                return;
                                            } else {
                                                c0250Ad3.execute(new RunnableC0233b(c0240i2, 4));
                                                return;
                                            }
                                        default:
                                            C0240i c0240i3 = c0240i;
                                            c0240i3.getClass();
                                            A1.r rVar3 = A1.r.f67A;
                                            E0 e04 = rVar3.f78m;
                                            String str9 = c0240i3.f7033d;
                                            String str10 = c0240i3.e;
                                            Context context4 = c0240i3.f7030a;
                                            if (!e04.i(context4, str9, str10)) {
                                                rVar3.f78m.c(context4, c0240i3.f7033d, c0240i3.e);
                                                return;
                                            } else {
                                                c0250Ad3.execute(new RunnableC0233b(c0240i3, 5));
                                                return;
                                            }
                                    }
                                }
                            });
                        }
                    }
                }
            });
            i6.create().show();
        } catch (WindowManager.BadTokenException unused) {
            E.l();
        }
    }

    public final void c(Context context) {
        final int i6;
        ArrayList arrayList = new ArrayList();
        int e = e("None", arrayList, true);
        final int e4 = e("Shake", arrayList, true);
        final int e6 = e("Flick", arrayList, true);
        int ordinal = this.f7031b.f9763r.ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                i6 = e;
            } else {
                i6 = e6;
            }
        } else {
            i6 = e4;
        }
        J j6 = A1.r.f67A.f70c;
        AlertDialog.Builder i7 = J.i(context);
        final AtomicInteger atomicInteger = new AtomicInteger(i6);
        i7.setTitle("Setup gesture");
        i7.setSingleChoiceItems((CharSequence[]) arrayList.toArray(new String[0]), i6, new DialogInterfaceOnClickListenerC0238g(0, atomicInteger));
        i7.setNegativeButton("Dismiss", new DialogInterfaceOnClickListenerC0238g(1, this));
        i7.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: com.google.android.gms.ads.internal.util.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i8) {
                C0240i c0240i = C0240i.this;
                c0240i.getClass();
                AtomicInteger atomicInteger2 = atomicInteger;
                if (atomicInteger2.get() != i6) {
                    int i9 = atomicInteger2.get();
                    int i10 = e4;
                    Pl pl = c0240i.f7031b;
                    if (i9 == i10) {
                        pl.k(Ml.f9354l, true);
                    } else if (atomicInteger2.get() == e6) {
                        pl.k(Ml.f9355m, true);
                    } else {
                        pl.k(Ml.f9353k, true);
                    }
                }
                c0240i.b();
            }
        });
        i7.setOnCancelListener(new DialogInterfaceOnCancelListenerC0192i(1, this));
        i7.create().show();
    }

    public final boolean d(float f6, float f7, float f8, float f9) {
        float abs = Math.abs(this.f7036i.x - f6);
        int i6 = this.f7035h;
        if (abs < i6 && Math.abs(this.f7036i.y - f7) < i6 && Math.abs(this.f7037j.x - f8) < i6 && Math.abs(this.f7037j.y - f9) < i6) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(100);
        sb.append("{Dialog: ");
        sb.append(this.f7032c);
        sb.append(",DebugSignal: ");
        sb.append(this.f7034f);
        sb.append(",AFMA Version: ");
        sb.append(this.e);
        sb.append(",Ad Unit ID: ");
        return Up.q(sb, this.f7033d, "}");
    }
}
