package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes.dex */
public final class Hm implements Qv {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f8630k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0837jr f8631l;

    public /* synthetic */ Hm(InterfaceC0837jr interfaceC0837jr, int i6) {
        this.f8630k = i6;
        this.f8631l = interfaceC0837jr;
    }

    @Override // com.google.android.gms.internal.ads.Qv
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ void mo6l(Object obj) {
        switch (this.f8630k) {
            case 0:
                try {
                    this.f8631l.k((SQLiteDatabase) obj);
                    return;
                } catch (Exception e) {
                    E1.k.e("Error executing function on offline signal database: ".concat(String.valueOf(e.getMessage())));
                    return;
                }
            default:
                try {
                    this.f8631l.k((SQLiteDatabase) obj);
                    return;
                } catch (Exception e4) {
                    E1.k.e("Error executing function on offline buffered ping database: ".concat(String.valueOf(e4.getMessage())));
                    return;
                }
        }
    }

    @Override // com.google.android.gms.internal.ads.Qv
    public final void w(Throwable th) {
        switch (this.f8630k) {
            case 0:
                E1.k.e("Failed to get offline signal database: ".concat(String.valueOf(th.getMessage())));
                return;
            default:
                E1.k.e("Failed to get offline buffered ping database: ".concat(String.valueOf(th.getMessage())));
                return;
        }
    }
}
