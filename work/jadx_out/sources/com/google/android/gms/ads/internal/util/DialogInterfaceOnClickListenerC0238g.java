package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.ads.internal.util.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC0238g implements DialogInterface.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f7023k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f7024l;

    public /* synthetic */ DialogInterfaceOnClickListenerC0238g(int i6, Object obj) {
        this.f7023k = i6;
        this.f7024l = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f7023k) {
            case 0:
                ((AtomicInteger) this.f7024l).set(i6);
                return;
            case 1:
                ((C0240i) this.f7024l).b();
                return;
            default:
                J j6 = A1.r.f67A.f70c;
                J.q((Context) ((RunnableC0242k) this.f7024l).f7045n, Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push"));
                return;
        }
    }
}
