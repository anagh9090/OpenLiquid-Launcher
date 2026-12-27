package com.luutinhit.launcher6.ioslauncher;

import android.graphics.Bitmap;
import com.luutinhit.launcher6.A0;
import com.luutinhit.launcher6.C1647s0;
import com.luutinhit.launcher6.FastBitmapDrawable;
import com.luutinhit.launcher6.Folder;
import com.luutinhit.launcher6.RunnableC1644r1;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.core.LiquidGlassView;
import java.util.ArrayList;
import m3.C1957e;
import m3.C1963k;
import w3.H;
import w3.M;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18381k = 2;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f18382l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f18383m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f18384n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f18385o;

    public /* synthetic */ b(int i6, RunnableC1644r1 runnableC1644r1, ArrayList arrayList, boolean z5) {
        this.f18384n = arrayList;
        this.f18383m = i6;
        this.f18382l = z5;
        this.f18385o = runnableC1644r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiquidGlassView liquidGlassView;
        C1957e c1957e;
        switch (this.f18381k) {
            case 0:
                ((IOSLauncher) this.f18384n).lambda$refreshUiForNightModeChange$3((Workspace) this.f18385o, this.f18383m, this.f18382l);
                return;
            case 1:
                C1963k c1963k = (C1963k) this.f18384n;
                if (!c1963k.f22866C) {
                    c1963k.f22898z = false;
                    if (this.f18382l && (liquidGlassView = (LiquidGlassView) c1963k.f22875a.get()) != null && liquidGlassView.isAttachedToWindow()) {
                        c1963k.f22897y = this.f18383m;
                        int i6 = c1963k.f22892t;
                        int i7 = c1963k.f22893u;
                        Bitmap bitmap = (Bitmap) this.f18385o;
                        liquidGlassView.R(bitmap, 0, 0, false, i6, i7);
                        liquidGlassView.b0();
                        A0 a02 = c1963k.f22871H;
                        if (a02 != null) {
                            int i8 = c1963k.f22892t;
                            int i9 = c1963k.f22893u;
                            String str = Folder.f16829l0;
                            Folder folder = (Folder) a02.f16477k;
                            if (folder.isAttachedToWindow() && (c1957e = folder.f16878x) != null) {
                                c1957e.f(bitmap, 0, 0, i8, i9);
                            }
                        }
                    }
                    if (c1963k.f22864A) {
                        c1963k.f22864A = false;
                        long j6 = c1963k.f22873J;
                        c1963k.f22873J = 0L;
                        c1963k.d(j6);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f18384n;
                int i10 = this.f18383m;
                boolean z5 = this.f18382l;
                RunnableC1644r1 runnableC1644r1 = (RunnableC1644r1) this.f18385o;
                try {
                    int size = arrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        if (i10 > 0) {
                            if (M.f24670x != i10) {
                                return;
                            }
                        }
                        Bitmap bitmap2 = (Bitmap) arrayList.get(i11);
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap r5 = M.r(bitmap2);
                            if (z5 && r5 != null && r5 != bitmap2 && !r5.isRecycled()) {
                                C1647s0 c1647s0 = FastBitmapDrawable.f16775G;
                                if (!r5.isRecycled()) {
                                    FastBitmapDrawable.g(r5, 1);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
                if (runnableC1644r1 != null) {
                    if (i10 <= 0 || M.f24670x == i10) {
                        M.f24642h0.post(new H(i10, runnableC1644r1, 1));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ b(IOSLauncher iOSLauncher, Workspace workspace, int i6, boolean z5) {
        this.f18384n = iOSLauncher;
        this.f18385o = workspace;
        this.f18383m = i6;
        this.f18382l = z5;
    }

    public /* synthetic */ b(C1963k c1963k, boolean z5, int i6, Bitmap bitmap) {
        this.f18384n = c1963k;
        this.f18382l = z5;
        this.f18383m = i6;
        this.f18385o = bitmap;
    }
}
