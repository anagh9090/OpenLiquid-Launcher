package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;
import android.provider.CalendarContract;

/* renamed from: com.google.android.gms.internal.ads.nb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class DialogInterfaceOnClickListenerC0997nb implements DialogInterface.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f13250k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C1041ob f13251l;

    public /* synthetic */ DialogInterfaceOnClickListenerC0997nb(C1041ob c1041ob, int i6) {
        this.f13250k = i6;
        this.f13251l = c1041ob;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i6) {
        switch (this.f13250k) {
            case 0:
                C1041ob c1041ob = this.f13251l;
                Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
                data.putExtra("title", c1041ob.f13375q);
                data.putExtra("eventLocation", c1041ob.f13379u);
                data.putExtra("description", c1041ob.f13378t);
                long j6 = c1041ob.f13376r;
                if (j6 > -1) {
                    data.putExtra("beginTime", j6);
                }
                long j7 = c1041ob.f13377s;
                if (j7 > -1) {
                    data.putExtra("endTime", j7);
                }
                data.setFlags(268435456);
                com.google.android.gms.ads.internal.util.J j8 = A1.r.f67A.f70c;
                com.google.android.gms.ads.internal.util.J.p(c1041ob.f13374p, data);
                return;
            default:
                this.f13251l.q("Operation denied by user.");
                return;
        }
    }
}
