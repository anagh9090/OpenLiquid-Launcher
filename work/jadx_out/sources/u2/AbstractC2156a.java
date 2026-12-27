package u2;

import B.c;
import O.S;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.datepicker.m;

/* renamed from: u2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2156a extends c {

    /* renamed from: a, reason: collision with root package name */
    public m f24286a;

    @Override // B.c
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i6) {
        s(coordinatorLayout, view, i6);
        if (this.f24286a == null) {
            this.f24286a = new m(view);
        }
        m mVar = this.f24286a;
        View view2 = mVar.f16200k;
        mVar.f16201l = view2.getTop();
        mVar.f16202m = view2.getLeft();
        m mVar2 = this.f24286a;
        View view3 = mVar2.f16200k;
        S.j(0 - (view3.getTop() - mVar2.f16201l), view3);
        S.i(0 - (view3.getLeft() - mVar2.f16202m), view3);
        return true;
    }

    public void s(CoordinatorLayout coordinatorLayout, View view, int i6) {
        coordinatorLayout.j(i6, view);
    }
}
