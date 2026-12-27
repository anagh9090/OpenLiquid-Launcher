package d3;

import a3.C0163a;

/* renamed from: d3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1724b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f21111a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0163a f21112b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0163a f21113c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0163a f21114d;

    static {
        boolean z5;
        try {
            Class.forName("java.sql.Date");
            z5 = true;
        } catch (ClassNotFoundException unused) {
            z5 = false;
        }
        f21111a = z5;
        if (z5) {
            f21112b = C1723a.f21107c;
            f21113c = C1723a.f21108d;
            f21114d = C1723a.e;
        } else {
            f21112b = null;
            f21113c = null;
            f21114d = null;
        }
    }
}
