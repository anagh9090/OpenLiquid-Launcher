package E3;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.util.TextViewCustomFont;
import com.luutinhit.launcherios.activity.LabelChangeActivity;
import r0.e0;

/* loaded from: classes.dex */
public final class o extends e0 implements View.OnClickListener {

    /* renamed from: E, reason: collision with root package name */
    public final TextViewCustomFont f1161E;

    /* renamed from: F, reason: collision with root package name */
    public final AppCompatImageView f1162F;

    /* renamed from: G, reason: collision with root package name */
    public final View f1163G;

    /* renamed from: H, reason: collision with root package name */
    public Boolean f1164H;

    /* renamed from: I, reason: collision with root package name */
    public final /* synthetic */ p f1165I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, View view) {
        super(view);
        this.f1165I = pVar;
        this.f1161E = (TextViewCustomFont) view.findViewById(R.id.label);
        this.f1162F = (AppCompatImageView) view.findViewById(R.id.icon_app);
        this.f1163G = view.findViewById(R.id.view);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int h6;
        p pVar = this.f1165I;
        if (pVar.f1166n != null && pVar.f1167o != null && (h6 = h()) != -1 && h6 < pVar.f1167o.size()) {
            J3.a aVar = (J3.a) pVar.f1167o.get(h6);
            LabelChangeActivity labelChangeActivity = pVar.f1166n;
            int i6 = aVar.f1793a;
            String str = aVar.f1795c;
            String str2 = aVar.f1796d;
            labelChangeActivity.getClass();
            try {
                labelChangeActivity.L(h6, str2, str);
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
