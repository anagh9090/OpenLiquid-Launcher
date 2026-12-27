package l;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import k.InterfaceC1846b;

/* loaded from: classes.dex */
public final class o extends FrameLayout implements InterfaceC1846b {

    /* renamed from: k, reason: collision with root package name */
    public final CollapsibleActionView f22239k;

    /* JADX WARN: Multi-variable type inference failed */
    public o(View view) {
        super(view.getContext());
        this.f22239k = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // k.InterfaceC1846b
    public final void a() {
        this.f22239k.onActionViewExpanded();
    }

    @Override // k.InterfaceC1846b
    public final void d() {
        this.f22239k.onActionViewCollapsed();
    }
}
