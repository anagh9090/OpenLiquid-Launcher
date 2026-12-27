package T4;

import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import q3.C2030b;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final C2030b f3473a;

    /* renamed from: b, reason: collision with root package name */
    public final List f3474b;

    /* renamed from: c, reason: collision with root package name */
    public List f3475c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f3476d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final C0121b f3477f;
    public final ProxySelector g;

    /* renamed from: h, reason: collision with root package name */
    public final C0131l f3478h;

    /* renamed from: i, reason: collision with root package name */
    public final SocketFactory f3479i;

    /* renamed from: j, reason: collision with root package name */
    public SSLSocketFactory f3480j;

    /* renamed from: k, reason: collision with root package name */
    public com.bumptech.glide.e f3481k;

    /* renamed from: l, reason: collision with root package name */
    public final c5.c f3482l;

    /* renamed from: m, reason: collision with root package name */
    public final C0125f f3483m;

    /* renamed from: n, reason: collision with root package name */
    public final C0121b f3484n;

    /* renamed from: o, reason: collision with root package name */
    public final C0121b f3485o;

    /* renamed from: p, reason: collision with root package name */
    public final f5.h f3486p;

    /* renamed from: q, reason: collision with root package name */
    public final C0121b f3487q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f3488r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f3489s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f3490t;

    /* renamed from: u, reason: collision with root package name */
    public int f3491u;

    /* renamed from: v, reason: collision with root package name */
    public int f3492v;

    /* renamed from: w, reason: collision with root package name */
    public int f3493w;

    /* renamed from: x, reason: collision with root package name */
    public int f3494x;

    /* JADX WARN: Type inference failed for: r0v5, types: [T4.b, java.lang.Object] */
    public w() {
        this.f3476d = new ArrayList();
        this.e = new ArrayList();
        this.f3473a = new C2030b(2);
        this.f3474b = x.f3495I;
        this.f3475c = x.f3496J;
        this.f3477f = new Object();
        ProxySelector proxySelector = ProxySelector.getDefault();
        this.g = proxySelector;
        if (proxySelector == null) {
            this.g = new ProxySelector();
        }
        this.f3478h = C0131l.f3433a;
        this.f3479i = SocketFactory.getDefault();
        this.f3482l = c5.c.f6752a;
        this.f3483m = C0125f.f3393c;
        C0121b c0121b = C0121b.f3377a;
        this.f3484n = c0121b;
        this.f3485o = c0121b;
        this.f3486p = new f5.h(17);
        this.f3487q = C0121b.f3378b;
        this.f3488r = true;
        this.f3489s = true;
        this.f3490t = true;
        this.f3491u = 0;
        this.f3492v = 10000;
        this.f3493w = 10000;
        this.f3494x = 10000;
    }

    public w(x xVar) {
        ArrayList arrayList = new ArrayList();
        this.f3476d = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.e = arrayList2;
        this.f3473a = xVar.f3505k;
        this.f3474b = xVar.f3506l;
        this.f3475c = xVar.f3507m;
        arrayList.addAll(xVar.f3508n);
        arrayList2.addAll(xVar.f3509o);
        this.f3477f = xVar.f3510p;
        this.g = xVar.f3511q;
        this.f3478h = xVar.f3512r;
        this.f3479i = xVar.f3513s;
        this.f3480j = xVar.f3514t;
        this.f3481k = xVar.f3515u;
        this.f3482l = xVar.f3516v;
        this.f3483m = xVar.f3517w;
        this.f3484n = xVar.f3518x;
        this.f3485o = xVar.f3519y;
        this.f3486p = xVar.f3520z;
        this.f3487q = xVar.f3497A;
        this.f3488r = xVar.f3498B;
        this.f3489s = xVar.f3499C;
        this.f3490t = xVar.f3500D;
        this.f3491u = xVar.f3501E;
        this.f3492v = xVar.f3502F;
        this.f3493w = xVar.f3503G;
        this.f3494x = xVar.f3504H;
    }
}
