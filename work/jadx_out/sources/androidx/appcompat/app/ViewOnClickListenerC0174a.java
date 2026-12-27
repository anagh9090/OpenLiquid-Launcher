package androidx.appcompat.app;

import android.view.View;
import android.widget.Button;

/* renamed from: androidx.appcompat.app.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC0174a implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f4872k;

    public ViewOnClickListenerC0174a(g gVar) {
        this.f4872k = gVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g gVar = this.f4872k;
        Button button = gVar.f4895h;
        gVar.f4911x.obtainMessage(1, gVar.f4891b).sendToTarget();
    }
}
