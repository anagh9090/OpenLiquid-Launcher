package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.is, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0795is extends AbstractC0664fs {
    public WebView e;

    /* renamed from: f, reason: collision with root package name */
    public Long f12557f;
    public final Map g;

    public C0795is(String str, Map map) {
        super(str);
        this.f12557f = null;
        this.g = map;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0664fs
    public final void b() {
        long convert;
        super.b();
        if (this.f12557f == null) {
            convert = 4000;
        } else {
            convert = TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f12557f.longValue(), TimeUnit.NANOSECONDS);
        }
        new Handler().postDelayed(new RunnableC0746hm(this), Math.max(4000 - convert, 2000L));
        this.e = null;
    }

    @Override // com.google.android.gms.internal.ads.AbstractC0664fs
    public final void d(Pr pr, C0805j2 c0805j2) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap((HashMap) c0805j2.f12585n);
        Iterator it = unmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            e(pr, c0805j2, jSONObject);
        } else {
            unmodifiableMap.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [com.google.android.gms.internal.ads.qs, java.lang.ref.WeakReference] */
    @Override // com.google.android.gms.internal.ads.AbstractC0664fs
    public final void f() {
        WebView webView = new WebView(C0533cs.f11665m.f11667l);
        this.e = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.e.getSettings().setAllowContentAccess(false);
        this.e.getSettings().setAllowFileAccess(false);
        this.e.setWebViewClient(new A1.l(1, this));
        this.f12188b = new WeakReference(this.e);
        K.e0(this.e, null);
        Map map = this.g;
        Iterator it = map.keySet().iterator();
        if (!it.hasNext()) {
            this.f12557f = Long.valueOf(System.nanoTime());
        } else {
            map.get((String) it.next()).getClass();
            throw new ClassCastException();
        }
    }
}
