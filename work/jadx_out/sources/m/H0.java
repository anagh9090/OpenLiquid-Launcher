package m;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* loaded from: classes.dex */
public final class H0 implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Toolbar f22385k;

    public H0(Toolbar toolbar) {
        this.f22385k = toolbar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        l.m mVar;
        I0 i02 = this.f22385k.f5269V;
        if (i02 == null) {
            mVar = null;
        } else {
            mVar = i02.f22389l;
        }
        if (mVar != null) {
            mVar.collapseActionView();
        }
    }
}
