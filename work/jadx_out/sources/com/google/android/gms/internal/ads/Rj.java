package com.google.android.gms.internal.ads;

import a2.C0162a;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class Rj implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final Dk f9992k;

    /* renamed from: l, reason: collision with root package name */
    public final C0162a f9993l;

    /* renamed from: m, reason: collision with root package name */
    public X8 f9994m;

    /* renamed from: n, reason: collision with root package name */
    public C0812j9 f9995n;

    /* renamed from: o, reason: collision with root package name */
    public String f9996o;

    /* renamed from: p, reason: collision with root package name */
    public Long f9997p;

    /* renamed from: q, reason: collision with root package name */
    public WeakReference f9998q;

    public Rj(Dk dk, C0162a c0162a) {
        this.f9992k = dk;
        this.f9993l = c0162a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2;
        WeakReference weakReference = this.f9998q;
        if (weakReference != null && weakReference.get() == view) {
            if (this.f9996o != null && this.f9997p != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("id", this.f9996o);
                this.f9993l.getClass();
                hashMap.put("time_interval", String.valueOf(System.currentTimeMillis() - this.f9997p.longValue()));
                hashMap.put("messageType", "onePointFiveClick");
                this.f9992k.b(hashMap);
            }
            this.f9996o = null;
            this.f9997p = null;
            WeakReference weakReference2 = this.f9998q;
            if (weakReference2 != null && (view2 = (View) weakReference2.get()) != null) {
                view2.setClickable(false);
                view2.setOnClickListener(null);
                this.f9998q = null;
            }
        }
    }
}
