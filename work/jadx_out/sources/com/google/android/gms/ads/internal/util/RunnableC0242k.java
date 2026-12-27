package com.google.android.gms.ads.internal.util;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import com.luutinhit.launcher6.Workspace;

/* renamed from: com.google.android.gms.ads.internal.util.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0242k implements Runnable {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7042k = 0;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f7043l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f7044m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Object f7045n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f7046o;

    public RunnableC0242k(Context context, String str, boolean z5, boolean z6) {
        this.f7045n = context;
        this.f7046o = str;
        this.f7043l = z5;
        this.f7044m = z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f7042k) {
            case 0:
                J j6 = A1.r.f67A.f70c;
                AlertDialog.Builder i6 = J.i((Context) this.f7045n);
                i6.setMessage((String) this.f7046o);
                if (this.f7043l) {
                    i6.setTitle("Error");
                } else {
                    i6.setTitle("Info");
                }
                if (this.f7044m) {
                    i6.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
                } else {
                    i6.setPositiveButton("Learn More", new DialogInterfaceOnClickListenerC0238g(2, this));
                    i6.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
                }
                i6.create().show();
                return;
            default:
                ((Workspace) this.f7046o).o1(this.f7043l, (Runnable) this.f7045n, 0, this.f7044m);
                return;
        }
    }

    public RunnableC0242k(Workspace workspace, boolean z5, Runnable runnable, boolean z6) {
        this.f7046o = workspace;
        this.f7043l = z5;
        this.f7045n = runnable;
        this.f7044m = z6;
    }
}
