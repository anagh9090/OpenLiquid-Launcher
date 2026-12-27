package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* renamed from: androidx.appcompat.app.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0176c implements AdapterView.OnItemClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f4875k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f4876l;

    public C0176c(d dVar, g gVar) {
        this.f4876l = dVar;
        this.f4875k = gVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j6) {
        d dVar = this.f4876l;
        DialogInterface.OnClickListener onClickListener = dVar.f4884j;
        g gVar = this.f4875k;
        onClickListener.onClick(gVar.f4891b, i6);
        if (!dVar.f4886l) {
            gVar.f4891b.dismiss();
        }
    }
}
