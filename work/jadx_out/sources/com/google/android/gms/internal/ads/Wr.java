package com.google.android.gms.internal.ads;

import android.view.View;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class Wr extends Zr {

    /* renamed from: n, reason: collision with root package name */
    public static final Wr f10870n = new Object();

    @Override // com.google.android.gms.internal.ads.Zr
    public final void a(boolean z5) {
        String str;
        Iterator it = Collections.unmodifiableCollection(Xr.f10972c.f10973a).iterator();
        while (it.hasNext()) {
            AbstractC0664fs abstractC0664fs = ((Pr) it.next()).f9789d;
            if (abstractC0664fs.f12188b.get() != 0) {
                if (true != z5) {
                    str = "backgrounded";
                } else {
                    str = "foregrounded";
                }
                K.v(abstractC0664fs.a(), "setState", str, abstractC0664fs.f12187a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.Zr
    public final boolean b() {
        Iterator it = Collections.unmodifiableCollection(Xr.f10972c.f10974b).iterator();
        while (it.hasNext()) {
            View view = (View) ((Pr) it.next()).f9788c.get();
            if (view != null && view.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
