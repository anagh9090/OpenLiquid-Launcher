package com.luutinhit.launcher6;

import android.graphics.Bitmap;
import java.util.ArrayList;
import w3.AbstractC2180b;

/* renamed from: com.luutinhit.launcher6.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1650t implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f19122k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f19123l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f19124m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f19125n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f19126o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f19127p;

    public /* synthetic */ RunnableC1650t(BlurScreenLayout blurScreenLayout, int i6, C c6, int i7, boolean z5) {
        this.f19126o = blurScreenLayout;
        this.f19123l = i6;
        this.f19127p = c6;
        this.f19124m = i7;
        this.f19125n = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        int i6;
        int i7 = 1;
        switch (this.f19122k) {
            case 0:
                Boolean bool = BlurScreenLayout.f16524T;
                C c6 = (C) this.f19127p;
                int i8 = this.f19124m;
                boolean z6 = this.f19125n;
                BlurScreenLayout blurScreenLayout = (BlurScreenLayout) this.f19126o;
                int i9 = this.f19123l;
                blurScreenLayout.f16547n.post(new RunnableC1646s(blurScreenLayout, i9, blurScreenLayout.i(i9, i8, c6, z6), 2));
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f19126o;
                int i10 = this.f19123l;
                int i11 = this.f19124m;
                boolean z7 = this.f19125n;
                RunnableC1644r1 runnableC1644r1 = (RunnableC1644r1) this.f19127p;
                try {
                    int size = arrayList.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        if (i10 > 0) {
                            if (w3.M.f24670x != i10) {
                                return;
                            }
                        }
                        Bitmap bitmap = (Bitmap) arrayList.get(i12);
                        if (bitmap != null && !bitmap.isRecycled()) {
                            if (i11 == 3) {
                                if (AbstractC2180b.p(bitmap)) {
                                    w3.M.v(bitmap, z7);
                                } else {
                                    if (w3.M.f(bitmap) == 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    C1647s0 c1647s0 = FastBitmapDrawable.f16775G;
                                    if (!bitmap.isRecycled()) {
                                        if (z5) {
                                            i6 = 0;
                                        } else {
                                            i6 = 2;
                                        }
                                        FastBitmapDrawable.g(bitmap, i6);
                                    }
                                }
                            } else if (i11 == 2) {
                                if (AbstractC2180b.p(bitmap)) {
                                    w3.M.A(bitmap);
                                } else {
                                    w3.M.f(bitmap);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                if (i10 <= 0 || w3.M.f24670x == i10) {
                    w3.M.f24642h0.post(new w3.I(i10, runnableC1644r1, i7));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ RunnableC1650t(ArrayList arrayList, int i6, int i7, boolean z5, RunnableC1644r1 runnableC1644r1) {
        this.f19126o = arrayList;
        this.f19123l = i6;
        this.f19124m = i7;
        this.f19125n = z5;
        this.f19127p = runnableC1644r1;
    }
}
