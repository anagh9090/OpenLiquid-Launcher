package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.renderscript.R;
import java.util.HashMap;

/* renamed from: com.google.android.gms.internal.ads.Pd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0347Pd extends FrameLayout {

    /* renamed from: A, reason: collision with root package name */
    public final ImageView f9716A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f9717B;

    /* renamed from: k, reason: collision with root package name */
    public final C0354Qe f9718k;

    /* renamed from: l, reason: collision with root package name */
    public final FrameLayout f9719l;

    /* renamed from: m, reason: collision with root package name */
    public final View f9720m;

    /* renamed from: n, reason: collision with root package name */
    public final C1513z7 f9721n;

    /* renamed from: o, reason: collision with root package name */
    public final RunnableC0341Od f9722o;

    /* renamed from: p, reason: collision with root package name */
    public final long f9723p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0329Md f9724q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9725r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9726s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9727t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f9728u;

    /* renamed from: v, reason: collision with root package name */
    public long f9729v;

    /* renamed from: w, reason: collision with root package name */
    public long f9730w;

    /* renamed from: x, reason: collision with root package name */
    public String f9731x;

    /* renamed from: y, reason: collision with root package name */
    public String[] f9732y;

    /* renamed from: z, reason: collision with root package name */
    public Bitmap f9733z;

    public C0347Pd(Context context, C0354Qe c0354Qe, int i6, boolean z5, C1513z7 c1513z7, C0383Vd c0383Vd) {
        super(context);
        AbstractC0329Md textureViewSurfaceTextureListenerC0323Ld;
        C1513z7 c1513z72;
        String str;
        this.f9718k = c0354Qe;
        this.f9721n = c1513z7;
        FrameLayout frameLayout = new FrameLayout(context);
        this.f9719l = frameLayout;
        addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        W1.w.e(c0354Qe.f9850k.f10191q);
        ViewTreeObserverOnGlobalLayoutListenerC0366Se viewTreeObserverOnGlobalLayoutListenerC0366Se = c0354Qe.f9850k;
        Object obj = viewTreeObserverOnGlobalLayoutListenerC0366Se.f10191q.f22687l;
        C0389Wd c0389Wd = new C0389Wd(context, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10189o, viewTreeObserverOnGlobalLayoutListenerC0366Se.U0(), c1513z7, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10171T);
        if (i6 == 2) {
            viewTreeObserverOnGlobalLayoutListenerC0366Se.P().getClass();
            textureViewSurfaceTextureListenerC0323Ld = new TextureViewSurfaceTextureListenerC0563de(context, c0389Wd, c0354Qe, z5, c0383Vd);
            c1513z72 = c1513z7;
        } else {
            c1513z72 = c1513z7;
            textureViewSurfaceTextureListenerC0323Ld = new TextureViewSurfaceTextureListenerC0323Ld(context, c0354Qe, z5, viewTreeObserverOnGlobalLayoutListenerC0366Se.P().b(), new C0389Wd(context, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10189o, viewTreeObserverOnGlobalLayoutListenerC0366Se.U0(), c1513z7, viewTreeObserverOnGlobalLayoutListenerC0366Se.f10171T));
        }
        this.f9724q = textureViewSurfaceTextureListenerC0323Ld;
        View view = new View(context);
        this.f9720m = view;
        view.setBackgroundColor(0);
        frameLayout.addView(textureViewSurfaceTextureListenerC0323Ld, new FrameLayout.LayoutParams(-1, -1, 17));
        C1161r7 c1161r7 = AbstractC1293u7.f14702z;
        B1.r rVar = B1.r.f441d;
        if (((Boolean) rVar.f444c.a(c1161r7)).booleanValue()) {
            frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringChildToFront(view);
        }
        if (((Boolean) rVar.f444c.a(AbstractC1293u7.f14686w)).booleanValue()) {
            i();
        }
        this.f9716A = new ImageView(context);
        this.f9723p = ((Long) rVar.f444c.a(AbstractC1293u7.f14416B)).longValue();
        boolean booleanValue = ((Boolean) rVar.f444c.a(AbstractC1293u7.f14696y)).booleanValue();
        this.f9728u = booleanValue;
        if (true != booleanValue) {
            str = "0";
        } else {
            str = "1";
        }
        c1513z72.b("spinner_used", str);
        this.f9722o = new RunnableC0341Od(this);
        textureViewSurfaceTextureListenerC0323Ld.v(this);
    }

    public final void a(int i6, int i7, int i8, int i9) {
        if (com.google.android.gms.ads.internal.util.E.l()) {
            StringBuilder r5 = Up.r("Set video bounds to x:", i6, ";y:", i7, ";w:");
            r5.append(i8);
            r5.append(";h:");
            r5.append(i9);
            com.google.android.gms.ads.internal.util.E.k(r5.toString());
        }
        if (i8 != 0 && i9 != 0) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i8, i9);
            layoutParams.setMargins(i6, i7, 0, 0);
            this.f9719l.setLayoutParams(layoutParams);
            requestLayout();
        }
    }

    public final void b() {
        C0354Qe c0354Qe = this.f9718k;
        if (c0354Qe.d() != null && this.f9726s && !this.f9727t) {
            c0354Qe.d().getWindow().clearFlags(128);
            this.f9726s = false;
        }
    }

    public final void c(String str, String... strArr) {
        Integer num;
        HashMap hashMap = new HashMap();
        AbstractC0329Md abstractC0329Md = this.f9724q;
        if (abstractC0329Md != null) {
            num = abstractC0329Md.z();
        } else {
            num = null;
        }
        if (num != null) {
            hashMap.put("playerId", num.toString());
        }
        hashMap.put("event", str);
        String str2 = null;
        for (String str3 : strArr) {
            if (str2 == null) {
                str2 = str3;
            } else {
                hashMap.put(str2, str3);
                str2 = null;
            }
        }
        this.f9718k.a("onVideoEvent", hashMap);
    }

    public final void d() {
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14457I1)).booleanValue()) {
            this.f9722o.a();
        }
        c("ended", new String[0]);
        b();
    }

    public final void e() {
        boolean z5 = false;
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14457I1)).booleanValue()) {
            RunnableC0341Od runnableC0341Od = this.f9722o;
            runnableC0341Od.f9618l = false;
            com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
            f6.removeCallbacks(runnableC0341Od);
            f6.postDelayed(runnableC0341Od, 250L);
        }
        C0354Qe c0354Qe = this.f9718k;
        if (c0354Qe.d() != null && !this.f9726s) {
            if ((c0354Qe.d().getWindow().getAttributes().flags & 128) != 0) {
                z5 = true;
            }
            this.f9727t = z5;
            if (!z5) {
                c0354Qe.d().getWindow().addFlags(128);
                this.f9726s = true;
            }
        }
        this.f9725r = true;
    }

    public final void f() {
        AbstractC0329Md abstractC0329Md = this.f9724q;
        if (abstractC0329Md != null && this.f9730w == 0) {
            c("canplaythrough", "duration", String.valueOf(abstractC0329Md.k() / 1000.0f), "videoWidth", String.valueOf(abstractC0329Md.n()), "videoHeight", String.valueOf(abstractC0329Md.l()));
        }
    }

    public final void finalize() {
        try {
            this.f9722o.a();
            AbstractC0329Md abstractC0329Md = this.f9724q;
            if (abstractC0329Md != null) {
                AbstractC0257Bd.e.execute(new G4(11, abstractC0329Md));
            }
        } finally {
            super.finalize();
        }
    }

    public final void g() {
        if (this.f9717B && this.f9733z != null) {
            ImageView imageView = this.f9716A;
            if (imageView.getParent() == null) {
                imageView.setImageBitmap(this.f9733z);
                imageView.invalidate();
                FrameLayout frameLayout = this.f9719l;
                frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.bringChildToFront(imageView);
            }
        }
        this.f9722o.a();
        this.f9730w = this.f9729v;
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0335Nd(this, 2));
    }

    public final void h(int i6, int i7) {
        if (this.f9728u) {
            C1161r7 c1161r7 = AbstractC1293u7.f14410A;
            B1.r rVar = B1.r.f441d;
            int max = Math.max(i6 / ((Integer) rVar.f444c.a(c1161r7)).intValue(), 1);
            int max2 = Math.max(i7 / ((Integer) rVar.f444c.a(c1161r7)).intValue(), 1);
            Bitmap bitmap = this.f9733z;
            if (bitmap != null && bitmap.getWidth() == max && this.f9733z.getHeight() == max2) {
                return;
            }
            this.f9733z = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
            this.f9717B = false;
        }
    }

    public final void i() {
        String string;
        AbstractC0329Md abstractC0329Md = this.f9724q;
        if (abstractC0329Md == null) {
            return;
        }
        TextView textView = new TextView(abstractC0329Md.getContext());
        Resources b2 = A1.r.f67A.g.b();
        if (b2 == null) {
            string = "AdMob - ";
        } else {
            string = b2.getString(R.string.watermark_label_prefix);
        }
        textView.setText(String.valueOf(string).concat(abstractC0329Md.r()));
        textView.setTextColor(-65536);
        textView.setBackgroundColor(-256);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        FrameLayout frameLayout = this.f9719l;
        frameLayout.addView(textView, layoutParams);
        frameLayout.bringChildToFront(textView);
    }

    public final void j() {
        AbstractC0329Md abstractC0329Md = this.f9724q;
        if (abstractC0329Md != null) {
            long i6 = abstractC0329Md.i();
            if (this.f9729v != i6 && i6 > 0) {
                float f6 = ((float) i6) / 1000.0f;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14446G1)).booleanValue()) {
                    String valueOf = String.valueOf(f6);
                    String valueOf2 = String.valueOf(abstractC0329Md.q());
                    String valueOf3 = String.valueOf(abstractC0329Md.o());
                    String valueOf4 = String.valueOf(abstractC0329Md.p());
                    String valueOf5 = String.valueOf(abstractC0329Md.j());
                    A1.r.f67A.f75j.getClass();
                    c("timeupdate", "time", valueOf, "totalBytes", valueOf2, "qoeCachedBytes", valueOf3, "qoeLoadedBytes", valueOf4, "droppedFrames", valueOf5, "reportTime", String.valueOf(System.currentTimeMillis()));
                } else {
                    c("timeupdate", "time", String.valueOf(f6));
                }
                this.f9729v = i6;
            }
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z5) {
        super.onWindowFocusChanged(z5);
        RunnableC0341Od runnableC0341Od = this.f9722o;
        if (z5) {
            runnableC0341Od.f9618l = false;
            com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
            f6.removeCallbacks(runnableC0341Od);
            f6.postDelayed(runnableC0341Od, 250L);
        } else {
            runnableC0341Od.a();
            this.f9730w = this.f9729v;
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0341Od(this, z5, 0));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i6) {
        super.onWindowVisibilityChanged(i6);
        boolean z5 = false;
        RunnableC0341Od runnableC0341Od = this.f9722o;
        if (i6 == 0) {
            runnableC0341Od.f9618l = false;
            com.google.android.gms.ads.internal.util.F f6 = com.google.android.gms.ads.internal.util.J.f6997l;
            f6.removeCallbacks(runnableC0341Od);
            f6.postDelayed(runnableC0341Od, 250L);
            z5 = true;
        } else {
            runnableC0341Od.a();
            this.f9730w = this.f9729v;
        }
        com.google.android.gms.ads.internal.util.J.f6997l.post(new RunnableC0341Od(this, z5, 1));
    }
}
