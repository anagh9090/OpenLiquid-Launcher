package I3;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.C1553a2;
import com.luutinhit.launcher6.C1557b2;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.Launcher;
import com.luutinhit.launcher6.V2;
import com.luutinhit.launcher6.Workspace;
import com.luutinhit.launcher6.editscreen.LinearLayoutRound;
import com.luutinhit.launcher6.editscreen.SmoothButton;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class j extends androidx.appcompat.app.h {

    /* renamed from: n, reason: collision with root package name */
    public final WeakReference f1698n;

    /* renamed from: o, reason: collision with root package name */
    public final LinearLayoutRound f1699o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f1700p;

    /* renamed from: q, reason: collision with root package name */
    public final LinearLayoutRound f1701q;

    /* renamed from: r, reason: collision with root package name */
    public final AppCompatEditText f1702r;

    /* renamed from: s, reason: collision with root package name */
    public final SmoothButton f1703s;

    /* renamed from: t, reason: collision with root package name */
    public final SmoothButton f1704t;

    /* renamed from: u, reason: collision with root package name */
    public WeakReference f1705u;

    /* renamed from: v, reason: collision with root package name */
    public long f1706v;

    /* renamed from: w, reason: collision with root package name */
    public int f1707w;

    public j(Launcher launcher) {
        super(launcher, 0);
        this.f1706v = -1L;
        this.f1707w = 0;
        this.f1698n = new WeakReference(launcher);
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.ios_alert_dialog, (ViewGroup) null);
        this.f1699o = (LinearLayoutRound) inflate.findViewById(R.id.dialog_root);
        this.f1700p = (TextView) inflate.findViewById(R.id.dialog_title);
        this.f1701q = (LinearLayoutRound) inflate.findViewById(R.id.input_label_container);
        AppCompatEditText appCompatEditText = (AppCompatEditText) inflate.findViewById(R.id.widget_change_label_edit_text);
        this.f1702r = appCompatEditText;
        SmoothButton smoothButton = (SmoothButton) inflate.findViewById(R.id.widget_change_label_cancel);
        this.f1703s = smoothButton;
        SmoothButton smoothButton2 = (SmoothButton) inflate.findViewById(R.id.widget_change_label_confirm);
        this.f1704t = smoothButton2;
        appCompatEditText.setOnEditorActionListener(new h(this, 0));
        if (smoothButton != null) {
            final int i6 = 0;
            smoothButton.setOnClickListener(new View.OnClickListener(this) { // from class: I3.i

                /* renamed from: l, reason: collision with root package name */
                public final /* synthetic */ j f1697l;

                {
                    this.f1697l = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i6) {
                        case 0:
                            this.f1697l.dismiss();
                            return;
                        default:
                            this.f1697l.f();
                            return;
                    }
                }
            });
        }
        final int i7 = 1;
        smoothButton2.setOnClickListener(new View.OnClickListener(this) { // from class: I3.i

            /* renamed from: l, reason: collision with root package name */
            public final /* synthetic */ j f1697l;

            {
                this.f1697l = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        this.f1697l.dismiss();
                        return;
                    default:
                        this.f1697l.f();
                        return;
                }
            }
        });
        androidx.appcompat.app.g gVar = this.f4915m;
        gVar.f4894f = inflate;
        gVar.g = false;
        setOnDismissListener(new H3.b(1, this));
    }

    public final void f() {
        C1553a2 c1553a2;
        Workspace workspace;
        C1553a2 X02;
        V2 shortcutsAndWidgets;
        String str;
        Launcher launcher = (Launcher) this.f1698n.get();
        if (launcher != null && !launcher.isFinishing() && !launcher.isDestroyed()) {
            WeakReference weakReference = this.f1705u;
            C1553a2 c1553a22 = null;
            if (weakReference != null) {
                c1553a2 = (C1553a2) weakReference.get();
            } else {
                c1553a2 = null;
            }
            if ((c1553a2 == null || !c1553a2.isAttachedToWindow()) && (workspace = launcher.getWorkspace()) != null) {
                long j6 = this.f1706v;
                if (j6 > 0) {
                    if (j6 > 0) {
                        int childCount = workspace.getChildCount();
                        int i6 = 0;
                        loop0: while (true) {
                            if (i6 >= childCount) {
                                break;
                            }
                            View childAt = workspace.getChildAt(i6);
                            if ((childAt instanceof CellLayout) && (shortcutsAndWidgets = ((CellLayout) childAt).getShortcutsAndWidgets()) != null) {
                                int childCount2 = shortcutsAndWidgets.getChildCount();
                                for (int i7 = 0; i7 < childCount2; i7++) {
                                    View childAt2 = shortcutsAndWidgets.getChildAt(i7);
                                    if (childAt2 instanceof C1553a2) {
                                        C1553a2 c1553a23 = (C1553a2) childAt2;
                                        Object tag = childAt2.getTag();
                                        if ((tag instanceof C1557b2) && ((C1557b2) tag).f18357k == j6) {
                                            c1553a22 = c1553a23;
                                            break loop0;
                                        }
                                    }
                                }
                            }
                            i6++;
                        }
                    }
                    if (c1553a22 != null) {
                        c1553a2 = c1553a22;
                    }
                }
                int i8 = this.f1707w;
                if (i8 > 0 && (X02 = workspace.X0(i8)) != null) {
                    c1553a2 = X02;
                }
            }
            if (c1553a2 != null) {
                Editable text = this.f1702r.getText();
                if (text != null) {
                    str = text.toString().trim();
                } else {
                    str = "";
                }
                c1553a2.setLabel(str);
            }
        }
        dismiss();
    }

    public final void g(CharSequence charSequence) {
        Launcher launcher = (Launcher) this.f1698n.get();
        if (launcher != null && !launcher.isFinishing() && !launcher.isDestroyed()) {
            boolean F4 = com.bumptech.glide.d.F(launcher);
            com.bumptech.glide.d.a0(this.f1699o, F4);
            com.bumptech.glide.d.f0(this.f1700p, F4);
            LinearLayoutRound linearLayoutRound = this.f1701q;
            AppCompatEditText appCompatEditText = this.f1702r;
            com.bumptech.glide.d.b0(linearLayoutRound, appCompatEditText, F4);
            com.bumptech.glide.d.X(this.f1703s, F4);
            com.bumptech.glide.d.d0(this.f1704t, F4);
            if (charSequence == null) {
                charSequence = "";
            }
            if (!TextUtils.isEmpty(charSequence)) {
                appCompatEditText.setHint(charSequence);
            } else {
                appCompatEditText.setHint(R.string.appwidget_text);
            }
            appCompatEditText.setText(charSequence);
            appCompatEditText.setSelection(charSequence.length());
            appCompatEditText.requestFocus();
            if (!isShowing()) {
                show();
            }
            com.bumptech.glide.d.b(this, launcher, true);
        }
    }

    @Override // androidx.appcompat.app.h, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bumptech.glide.d.M(this);
    }
}
