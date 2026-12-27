package E3;

import android.content.Context;
import android.graphics.drawable.TransitionDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.Launcher;
import r0.e0;

/* loaded from: classes.dex */
public final class m extends e0 implements F3.c, View.OnClickListener, View.OnTouchListener {

    /* renamed from: E, reason: collision with root package name */
    public final RelativeLayout f1142E;

    /* renamed from: F, reason: collision with root package name */
    public final TextView f1143F;

    /* renamed from: G, reason: collision with root package name */
    public final AppCompatImageView f1144G;

    /* renamed from: H, reason: collision with root package name */
    public final AppCompatImageView f1145H;

    /* renamed from: I, reason: collision with root package name */
    public final View f1146I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f1147J;

    /* renamed from: K, reason: collision with root package name */
    public final /* synthetic */ n f1148K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, View view) {
        super(view);
        this.f1148K = nVar;
        this.f1142E = (RelativeLayout) view.findViewById(R.id.container);
        this.f1143F = (TextView) view.findViewById(R.id.tvItemName);
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(R.id.remove_icon);
        this.f1144G = (AppCompatImageView) view.findViewById(R.id.icon_app);
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) view.findViewById(R.id.ivReorder);
        this.f1145H = appCompatImageView2;
        this.f1146I = view.findViewById(R.id.divider_line);
        appCompatImageView.setOnClickListener(this);
        if (nVar.f1150o) {
            appCompatImageView2.setVisibility(0);
            appCompatImageView2.setOnTouchListener(this);
        }
    }

    @Override // F3.c
    public final void a(Context context) {
        RelativeLayout relativeLayout = this.f1142E;
        if (relativeLayout.getBackground() instanceof TransitionDrawable) {
            ((TransitionDrawable) relativeLayout.getBackground()).startTransition(Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT);
        }
        this.f1143F.setTextColor(android.support.v4.media.session.i.l(context, R.color.white));
    }

    @Override // F3.c
    public final void b(Context context) {
        RelativeLayout relativeLayout = this.f1142E;
        if (relativeLayout.getBackground() instanceof TransitionDrawable) {
            ((TransitionDrawable) relativeLayout.getBackground()).reverseTransition(Launcher.EXIT_SPRINGLOADED_MODE_SHORT_TIMEOUT);
        }
        n nVar = this.f1148K;
        nVar.t(context);
        this.f1143F.setTextColor(nVar.f1158w);
        F3.d dVar = nVar.f1149n;
        if (dVar != null) {
            dVar.f();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int h6 = h();
        if (h6 != -1) {
            this.f1148K.a(h6);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        F3.d dVar;
        if (motionEvent.getActionMasked() == 0 && (dVar = this.f1148K.f1149n) != null) {
            dVar.r(this);
            return true;
        }
        return true;
    }
}
