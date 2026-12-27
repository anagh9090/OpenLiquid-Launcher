package com.luutinhit.launcher6.leftpage.widgets;

import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.luutinhit.launcher6.BubbleTextView;
import com.luutinhit.launcher6.D2;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.f3;
import w3.AbstractC2180b;

/* renamed from: com.luutinhit.launcher6.leftpage.widgets.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1606i extends ViewGroup {

    /* renamed from: k, reason: collision with root package name */
    public final int f18875k;

    /* renamed from: l, reason: collision with root package name */
    public final int f18876l;

    /* renamed from: m, reason: collision with root package name */
    public final int f18877m;

    /* renamed from: n, reason: collision with root package name */
    public final AppSuggestionsWidget f18878n;

    /* renamed from: o, reason: collision with root package name */
    public final C1603f[] f18879o;

    /* renamed from: p, reason: collision with root package name */
    public final E3.h[] f18880p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean[] f18881q;

    /* renamed from: r, reason: collision with root package name */
    public int f18882r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f18883s;

    public C1606i(Context context, AppSuggestionsWidget appSuggestionsWidget, int i6) {
        super(context);
        this.f18882r = 0;
        this.f18883s = true;
        this.f18878n = appSuggestionsWidget;
        int max = Math.max(1, i6);
        this.f18875k = max;
        int max2 = Math.max(1, 2);
        this.f18876l = max2;
        int i7 = max * max2;
        this.f18877m = i7;
        this.f18879o = new C1603f[i7];
        this.f18880p = new E3.h[i7];
        this.f18881q = new boolean[i7];
        setClipToPadding(false);
        C3.b bVar = new C3.b(8, this);
        ViewOnLongClickListenerC1604g viewOnLongClickListenerC1604g = new ViewOnLongClickListenerC1604g(0, this);
        for (int i8 = 0; i8 < this.f18877m; i8++) {
            C1603f c1603f = new C1603f(context);
            c1603f.setVisibility(4);
            c1603f.setTag(Integer.valueOf(i8));
            c1603f.setOnClickListener(bVar);
            c1603f.setOnLongClickListener(viewOnLongClickListenerC1604g);
            this.f18879o[i8] = c1603f;
            addView(c1603f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0089 A[Catch: all -> 0x00aa, TryCatch #1 {all -> 0x00aa, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000a, B:9:0x0015, B:16:0x0022, B:18:0x0028, B:20:0x002e, B:21:0x0035, B:23:0x003f, B:25:0x0045, B:27:0x004b, B:29:0x005d, B:31:0x0062, B:41:0x007b, B:35:0x008e, B:38:0x0096, B:33:0x0089, B:46:0x0080, B:44:0x0088, B:48:0x0069, B:50:0x006f, B:52:0x000e), top: B:1:0x0000, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[Catch: all -> 0x00aa, TryCatch #1 {all -> 0x00aa, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000a, B:9:0x0015, B:16:0x0022, B:18:0x0028, B:20:0x002e, B:21:0x0035, B:23:0x003f, B:25:0x0045, B:27:0x004b, B:29:0x005d, B:31:0x0062, B:41:0x007b, B:35:0x008e, B:38:0x0096, B:33:0x0089, B:46:0x0080, B:44:0x0088, B:48:0x0069, B:50:0x006f, B:52:0x000e), top: B:1:0x0000, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096 A[Catch: all -> 0x00aa, TRY_LEAVE, TryCatch #1 {all -> 0x00aa, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000a, B:9:0x0015, B:16:0x0022, B:18:0x0028, B:20:0x002e, B:21:0x0035, B:23:0x003f, B:25:0x0045, B:27:0x004b, B:29:0x005d, B:31:0x0062, B:41:0x007b, B:35:0x008e, B:38:0x0096, B:33:0x0089, B:46:0x0080, B:44:0x0088, B:48:0x0069, B:50:0x006f, B:52:0x000e), top: B:1:0x0000, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Context context, View view, E3.h hVar, ComponentName componentName) {
        Launcher l2;
        boolean z5;
        Bundle bundle;
        try {
            Intent makeRestartActivityTask = Intent.makeRestartActivityTask(componentName);
            if (makeRestartActivityTask != null) {
                if (context instanceof Launcher) {
                    l2 = (Launcher) context;
                } else {
                    l2 = w3.j0.l(context);
                }
                if (l2 != null && !l2.isOpenCloseAnim) {
                    z5 = false;
                    bundle = null;
                    if (!z5 && l2 != null && l2.getStateTransitionAnimation() != null) {
                        Bitmap bitmap = hVar.f1126d;
                        if (f3.f18254f) {
                            l2.getStateTransitionAnimation().q(view, bitmap, componentName, null);
                        }
                        ActivityOptions b2 = l2.getStateTransitionAnimation().b(view, bitmap);
                        if (b2 == null && view.getWidth() > 0 && view.getHeight() > 0) {
                            b2 = ActivityOptions.makeScaleUpAnimation(view, 0, 0, view.getWidth(), view.getHeight());
                            if (Build.VERSION.SDK_INT >= 33) {
                                b2.setSplashScreenStyle(1);
                            }
                        }
                        if (b2 != null) {
                            bundle = b2.toBundle();
                        }
                    } else if (!z5 && l2.getStateTransitionAnimation() != null) {
                        D2 stateTransitionAnimation = l2.getStateTransitionAnimation();
                        stateTransitionAnimation.c();
                        stateTransitionAnimation.d();
                    }
                    if (bundle == null) {
                        try {
                            context.startActivity(makeRestartActivityTask, bundle);
                        } catch (ActivityNotFoundException e) {
                            throw e;
                        } catch (RuntimeException e4) {
                            e4.getMessage();
                            context.startActivity(makeRestartActivityTask);
                        }
                    } else {
                        context.startActivity(makeRestartActivityTask);
                    }
                    if (l2 == null) {
                        l2.recordAppLaunch(componentName.flattenToString());
                        return;
                    }
                    f3.f18262o.execute(new B3.t(7, context.getApplicationContext(), componentName.flattenToString()));
                    return;
                }
                z5 = true;
                bundle = null;
                if (!z5) {
                }
                if (!z5) {
                    D2 stateTransitionAnimation2 = l2.getStateTransitionAnimation();
                    stateTransitionAnimation2.c();
                    stateTransitionAnimation2.d();
                }
                if (bundle == null) {
                }
                if (l2 == null) {
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public final void b(float f6) {
        for (int i6 = 0; i6 < this.f18877m; i6++) {
            C1603f[] c1603fArr = this.f18879o;
            if (c1603fArr[i6].getVisibility() == 0) {
                C1603f c1603f = c1603fArr[i6];
                if (c1603f.B()) {
                    if (f6 != 0.0f) {
                        SparseArray sparseArray = BubbleTextView.f16569x1;
                        if (!AbstractC2180b.q()) {
                        }
                    }
                    c1603f.b0();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int i10 = i8 - i6;
        int i11 = i9 - i7;
        if (i10 > 0 && i11 > 0) {
            int i12 = this.f18875k;
            int min = Math.min(i10 / i12, i11 / this.f18876l);
            if (min <= 0) {
                min = 0;
            } else {
                int i13 = this.f18882r;
                if (i13 > 0) {
                    min = Math.min(i13, min);
                }
            }
            float max = Math.max(0.0f, (i10 - (i12 * min)) / (i12 + 1));
            boolean z6 = true;
            float max2 = Math.max(0.0f, (i11 - (r9 * min)) / (r9 + 1));
            if (getLayoutDirection() != 1) {
                z6 = false;
            }
            for (int i14 = 0; i14 < this.f18877m; i14++) {
                int i15 = i14 % i12;
                int i16 = i14 / i12;
                if (z6) {
                    i15 = (i12 - 1) - i15;
                }
                int round = Math.round(((i15 + 1) * max) + (i15 * min));
                int round2 = Math.round(((i16 + 1) * max2) + (i16 * min));
                this.f18879o[i14].layout(round, round2, round + min, round2 + min);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i6, int i7) {
        int size = View.MeasureSpec.getSize(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        setMeasuredDimension(size, size2);
        int min = Math.min(size / this.f18875k, size2 / this.f18876l);
        if (min <= 0) {
            min = 0;
        } else {
            int i8 = this.f18882r;
            if (i8 > 0) {
                min = Math.min(i8, min);
            }
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(min, 1073741824);
        for (int i9 = 0; i9 < this.f18877m; i9++) {
            this.f18879o[i9].measure(makeMeasureSpec, makeMeasureSpec);
        }
    }
}
