package E3;

import android.content.Context;
import android.graphics.drawable.TransitionDrawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import r0.e0;

/* loaded from: classes.dex */
public final class j extends e0 implements F3.c, View.OnClickListener {

    /* renamed from: E, reason: collision with root package name */
    public final RelativeLayout f1127E;

    /* renamed from: F, reason: collision with root package name */
    public final TextView f1128F;

    /* renamed from: G, reason: collision with root package name */
    public final AppCompatImageView f1129G;

    /* renamed from: H, reason: collision with root package name */
    public final View f1130H;

    /* renamed from: I, reason: collision with root package name */
    public Boolean f1131I;

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ k f1132J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, View view) {
        super(view);
        this.f1132J = kVar;
        this.f1127E = (RelativeLayout) view.findViewById(R.id.container);
        this.f1128F = (TextView) view.findViewById(R.id.tvItemName);
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(R.id.remove_icon);
        this.f1129G = (AppCompatImageView) view.findViewById(R.id.icon_app);
        this.f1130H = view.findViewById(R.id.divider_line);
        appCompatImageView.setOnClickListener(this);
    }

    @Override // F3.c
    public final void a(Context context) {
        RelativeLayout relativeLayout = this.f1127E;
        if (relativeLayout.getBackground() instanceof TransitionDrawable) {
            ((TransitionDrawable) relativeLayout.getBackground()).startTransition(200);
        }
        this.f1128F.setTextColor(android.support.v4.media.session.i.l(context, R.color.white));
    }

    @Override // F3.c
    public final void b(Context context) {
        RelativeLayout relativeLayout = this.f1127E;
        if (relativeLayout.getBackground() instanceof TransitionDrawable) {
            ((TransitionDrawable) relativeLayout.getBackground()).reverseTransition(200);
        }
        k kVar = this.f1132J;
        kVar.t(context);
        this.f1128F.setTextColor(kVar.f1140u);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int h6 = h();
        if (h6 != -1) {
            this.f1132J.a(h6);
        }
    }
}
