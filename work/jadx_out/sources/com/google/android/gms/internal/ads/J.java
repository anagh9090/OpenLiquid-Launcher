package com.google.android.gms.internal.ads;

import android.view.View;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.FolderIcon;
import com.luutinhit.launcher6.leftpage.widgets.AppSuggestionsWidget;
import h4.InterfaceC1795b;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class J implements com.luutinhit.launcher6.r3, f4.b {

    /* renamed from: k, reason: collision with root package name */
    public long f8804k;

    public /* synthetic */ J(long j6) {
        this.f8804k = j6;
    }

    @Override // f4.b
    public void a(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        boolean z5 = false;
        AppSuggestionsWidget.f18484s1 = false;
        AppSuggestionsWidget.f18486u1 = null;
        WeakHashMap weakHashMap = AppSuggestionsWidget.m1;
        if (weakHashMap.isEmpty()) {
            AppSuggestionsWidget.f18479n1 = null;
            AppSuggestionsWidget.f18482q1 = -1L;
            return;
        }
        if (this.f8804k != AppSuggestionsWidget.f18481p1) {
            z5 = true;
        }
        if (z5 && AppSuggestionsWidget.f18479n1 == null) {
            AppSuggestionsWidget.f18483r1 = true;
            if (AppSuggestionsWidget.P0()) {
                AppSuggestionsWidget.W0(180L, true);
                return;
            }
            return;
        }
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(arrayList));
        AppSuggestionsWidget.f18479n1 = unmodifiableList;
        AppSuggestionsWidget.f18482q1 = this.f8804k;
        if (z5) {
            AppSuggestionsWidget.f18483r1 = true;
        } else {
            AppSuggestionsWidget.f18480o1 = System.currentTimeMillis();
        }
        for (AppSuggestionsWidget appSuggestionsWidget : weakHashMap.keySet()) {
            if (appSuggestionsWidget != null && appSuggestionsWidget.isAttachedToWindow()) {
                appSuggestionsWidget.I0(unmodifiableList, this.f8804k);
            }
        }
        if (z5 && AppSuggestionsWidget.P0()) {
            AppSuggestionsWidget.W0(180L, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.google.android.gms.internal.ads.tC] */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.google.android.gms.internal.ads.tC] */
    public long b(ByteBuffer byteBuffer) {
        Y3 y32;
        X3 x32;
        long j6 = this.f8804k;
        if (j6 > 0) {
            return j6;
        }
        try {
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.flip();
            V3 v32 = new V3(new C0650fe(duplicate), C0694ge.f12263c);
            C0650fe c0650fe = v32.f13940l;
            ArrayList arrayList = v32.f13944p;
            if (c0650fe != null && v32.f13941m != AbstractC1166rC.f13938q) {
                arrayList = new C1254tC(arrayList, v32);
            }
            Iterator it = arrayList.iterator();
            while (true) {
                y32 = null;
                if (it.hasNext()) {
                    W3 w32 = (W3) it.next();
                    if (w32 instanceof X3) {
                        x32 = (X3) w32;
                        break;
                    }
                } else {
                    x32 = null;
                    break;
                }
            }
            C0650fe c0650fe2 = x32.f13940l;
            ArrayList arrayList2 = x32.f13944p;
            if (c0650fe2 != null && x32.f13941m != AbstractC1166rC.f13938q) {
                arrayList2 = new C1254tC(arrayList2, x32);
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                W3 w33 = (W3) it2.next();
                if (w33 instanceof Y3) {
                    y32 = (Y3) w33;
                    break;
                }
            }
            long j7 = (y32.f11010w * 1000) / y32.f11009v;
            this.f8804k = j7;
            return j7;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f4.b
    public void c(InterfaceC1795b interfaceC1795b) {
        AppSuggestionsWidget.f18486u1 = (AtomicReference) interfaceC1795b;
    }

    @Override // f4.b
    public void d() {
        AppSuggestionsWidget.f18484s1 = false;
        AppSuggestionsWidget.f18486u1 = null;
    }

    @Override // com.luutinhit.launcher6.r3
    public boolean h(AbstractC1584i1 abstractC1584i1, View view, FolderIcon folderIcon) {
        if (abstractC1584i1 != null && abstractC1584i1.f18357k == this.f8804k) {
            return true;
        }
        return false;
    }

    @Override // f4.b
    public void onError(Throwable th) {
        AppSuggestionsWidget.f18484s1 = false;
        AppSuggestionsWidget.f18486u1 = null;
        th.getMessage();
    }
}
