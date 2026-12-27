package com.luutinhit.launcher6;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.Im;
import java.util.Stack;
import w3.AbstractC2180b;
import w3.C2179a;
import w3.C2191m;

/* loaded from: classes.dex */
public final class E0 implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f16733k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f16734l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f16735m;

    /* renamed from: n, reason: collision with root package name */
    public final Object f16736n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f16737o;

    public /* synthetic */ E0(ViewGroup viewGroup, View view, C1636p0 c1636p0, boolean z5, int i6) {
        this.f16733k = i6;
        this.f16737o = viewGroup;
        this.f16735m = view;
        this.f16736n = c1636p0;
        this.f16734l = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawable;
        Bitmap bitmap;
        C2179a c2179a;
        Bitmap bitmap2;
        C2179a c2179a2;
        Bitmap bitmap3;
        switch (this.f16733k) {
            case 0:
                View view = (View) this.f16735m;
                C1636p0 c1636p0 = (C1636p0) this.f16736n;
                Folder folder = (Folder) this.f16737o;
                folder.F(view, c1636p0, this.f16734l);
                folder.f16858d0 = null;
                return;
            case 1:
                if (AbstractC2180b.q() && !((Stack) this.f16736n).isEmpty()) {
                    synchronized (((X0) this.f16737o)) {
                        int i6 = 0;
                        while (!((Stack) this.f16736n).isEmpty() && i6 < 8) {
                            try {
                                com.luutinhit.launcher6.compat.f fVar = (com.luutinhit.launcher6.compat.f) ((Stack) this.f16736n).pop();
                                if (fVar != null && fVar.b() != null) {
                                    ComponentName b2 = fVar.b();
                                    C2191m c2191m = new C2191m(b2, fVar.f());
                                    try {
                                        Im k5 = ((X0) this.f16737o).k(c2191m);
                                        int i7 = k5.f8763b;
                                        byte[] bArr = null;
                                        if (i7 == -1) {
                                            drawable = ((X0) this.f16737o).H(fVar);
                                        } else if (i7 == 1 && k5.f8762a > 0) {
                                            drawable = ((X0) this.f16737o).n(k5);
                                        } else {
                                            if (i7 != 2 && k5.f8764c == 0) {
                                                int v5 = ((X0) this.f16737o).v(c2191m, 0, String.valueOf(fVar.e()), fVar.a());
                                                if (v5 > 0) {
                                                    X0 x02 = (X0) this.f16737o;
                                                    x02.getClass();
                                                    if (v5 > 0) {
                                                        try {
                                                            drawable = x02.f17518h.getDrawable(v5);
                                                        } catch (Throwable unused) {
                                                        }
                                                    }
                                                } else {
                                                    drawable = ((X0) this.f16737o).H(fVar);
                                                }
                                            }
                                            drawable = null;
                                        }
                                        T0 t02 = (T0) ((X0) this.f16737o).f17522l.get(c2191m);
                                        if (t02 != null && (bitmap3 = t02.f17357a) != null && !bitmap3.isRecycled()) {
                                            bitmap = t02.f17357a;
                                        } else {
                                            bitmap = null;
                                        }
                                        if (drawable != null) {
                                            X0 x03 = (X0) this.f16737o;
                                            Context context = x03.f17518h;
                                            c2179a = AbstractC2180b.h(drawable, bitmap, x03.f17515c.f17382d);
                                        } else {
                                            c2179a = new C2179a(null, 16777216, false);
                                        }
                                        if (c2179a != null) {
                                            ContentValues contentValues = new ContentValues(2);
                                            contentValues.put("data3", Integer.valueOf(c2179a.f24719a));
                                            if (c2179a.a()) {
                                                bArr = AbstractC2180b.e(c2179a.f24720b);
                                            }
                                            if (bArr != null) {
                                                contentValues.put("data4", bArr);
                                            } else {
                                                contentValues.putNull("data4");
                                            }
                                            ((X0) this.f16737o).f17515c.j(contentValues, "componentName = ? AND profileId = ?", new String[]{b2.flattenToString(), (String) this.f16735m});
                                            if (t02 != null && (bitmap2 = t02.f17357a) != null && !bitmap2.isRecycled()) {
                                                t02.f17358b = c2179a.f24719a;
                                                t02.f17359c = c2179a.f24720b;
                                                boolean J2 = w3.M.J(b2);
                                                Bitmap bitmap4 = t02.f17357a;
                                                if (c2179a.f24721c == J2) {
                                                    c2179a2 = c2179a;
                                                } else {
                                                    c2179a2 = new C2179a(c2179a.f24720b, c2179a.f24719a, J2);
                                                }
                                                AbstractC2180b.r(bitmap4, c2179a2);
                                                if (c2179a.a()) {
                                                    this.f16734l = true;
                                                }
                                            } else {
                                                Bitmap bitmap5 = c2179a.f24720b;
                                                if (bitmap5 != null && !bitmap5.isRecycled()) {
                                                    c2179a.f24720b.recycle();
                                                }
                                            }
                                        }
                                    } catch (Throwable th) {
                                        b2.flattenToShortString();
                                        th.getMessage();
                                    }
                                    i6++;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    if (!((Stack) this.f16736n).isEmpty()) {
                        ((X0) this.f16737o).f17516d.postAtTime(this, X0.f17512w, SystemClock.uptimeMillis() + 4);
                        return;
                    } else {
                        if (this.f16734l) {
                            ((X0) this.f16737o).f17513a.execute(new D3.j(3));
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                View view2 = (View) this.f16735m;
                C1636p0 c1636p02 = (C1636p0) this.f16736n;
                Workspace workspace = (Workspace) this.f16737o;
                workspace.F(view2, c1636p02, this.f16734l);
                workspace.f17465M1 = null;
                return;
        }
    }

    public E0(X0 x02, long j6, Stack stack) {
        this.f16733k = 1;
        this.f16737o = x02;
        this.f16734l = false;
        this.f16735m = Long.toString(j6);
        this.f16736n = stack;
    }
}
