package P;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final int f2365a;

    /* renamed from: b, reason: collision with root package name */
    public final g f2366b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2367c;

    public a(int i6, g gVar, int i7) {
        this.f2365a = i6;
        this.f2366b = gVar;
        this.f2367c = i7;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f2365a);
        this.f2366b.f2382a.performAction(this.f2367c, bundle);
    }
}
