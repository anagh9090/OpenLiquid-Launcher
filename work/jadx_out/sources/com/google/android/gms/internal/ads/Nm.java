package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import androidx.fragment.app.AbstractC0189f;

/* loaded from: classes.dex */
public final class Nm extends AbstractC0189f {

    /* renamed from: r, reason: collision with root package name */
    public static final SparseArray f9486r;

    /* renamed from: m, reason: collision with root package name */
    public final Context f9487m;

    /* renamed from: n, reason: collision with root package name */
    public final P2.j f9488n;

    /* renamed from: o, reason: collision with root package name */
    public final TelephonyManager f9489o;

    /* renamed from: p, reason: collision with root package name */
    public final Km f9490p;

    /* renamed from: q, reason: collision with root package name */
    public int f9491q;

    static {
        SparseArray sparseArray = new SparseArray();
        f9486r = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), EnumC1512z6.CONNECTED);
        int ordinal = NetworkInfo.DetailedState.AUTHENTICATING.ordinal();
        EnumC1512z6 enumC1512z6 = EnumC1512z6.CONNECTING;
        sparseArray.put(ordinal, enumC1512z6);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), enumC1512z6);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), enumC1512z6);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), EnumC1512z6.DISCONNECTING);
        int ordinal2 = NetworkInfo.DetailedState.BLOCKED.ordinal();
        EnumC1512z6 enumC1512z62 = EnumC1512z6.DISCONNECTED;
        sparseArray.put(ordinal2, enumC1512z62);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), enumC1512z62);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), enumC1512z62);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), enumC1512z62);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), enumC1512z62);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), EnumC1512z6.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), enumC1512z6);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), enumC1512z6);
    }

    public Nm(Context context, P2.j jVar, Km km, C1049oj c1049oj, com.google.android.gms.ads.internal.util.H h6) {
        super(c1049oj, h6);
        this.f9487m = context;
        this.f9488n = jVar;
        this.f9490p = km;
        this.f9489o = (TelephonyManager) context.getSystemService("phone");
    }
}
