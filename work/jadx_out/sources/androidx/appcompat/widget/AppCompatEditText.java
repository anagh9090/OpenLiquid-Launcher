package androidx.appcompat.widget;

import B3.o;
import O.C0072e;
import O.C0074g;
import O.InterfaceC0071d;
import O.S;
import O.r;
import R.k;
import R0.f;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import com.bumptech.glide.d;
import com.google.android.renderscript.R;
import e2.e;
import f1.AbstractC1736a;
import m.AbstractC1899E;
import m.C1896B;
import m.E0;
import m.F0;
import m.O;

/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements r {

    /* renamed from: k, reason: collision with root package name */
    public final com.google.android.material.datepicker.c f5121k;

    /* renamed from: l, reason: collision with root package name */
    public final O f5122l;

    /* renamed from: m, reason: collision with root package name */
    public final C1896B f5123m;

    /* renamed from: n, reason: collision with root package name */
    public final k f5124n;

    /* renamed from: o, reason: collision with root package name */
    public final C1896B f5125o;

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // O.r
    public final C0074g a(C0074g c0074g) {
        this.f5124n.getClass();
        return k.a(this, c0074g);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.datepicker.c cVar = this.f5121k;
        if (cVar != null) {
            cVar.a();
        }
        O o5 = this.f5122l;
        if (o5 != null) {
            o5.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return d.i0(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        com.google.android.material.datepicker.c cVar = this.f5121k;
        if (cVar != null) {
            return cVar.i();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        com.google.android.material.datepicker.c cVar = this.f5121k;
        if (cVar != null) {
            return cVar.j();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        C1896B c1896b;
        Object systemService;
        TextClassifier textClassifier;
        if (Build.VERSION.SDK_INT < 28 && (c1896b = this.f5123m) != null) {
            TextClassifier textClassifier2 = (TextClassifier) c1896b.f22339c;
            if (textClassifier2 == null) {
                systemService = ((TextView) c1896b.f22338b).getContext().getSystemService((Class<Object>) AbstractC1736a.B());
                TextClassificationManager j6 = AbstractC1736a.j(systemService);
                if (j6 != null) {
                    textClassifier = j6.getTextClassifier();
                    return textClassifier;
                }
                return TextClassifier.NO_OP;
            }
            return textClassifier2;
        }
        return super.getTextClassifier();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r1 != null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r6 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006a, code lost:
    
        if (r1 != null) goto L23;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i6;
        String[] g;
        String[] stringArray;
        InputConnection eVar;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f5122l.getClass();
        O.f(editorInfo, onCreateInputConnection, this);
        e.E(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && (i6 = Build.VERSION.SDK_INT) <= 30 && (g = S.g(this)) != null) {
            if (i6 >= 25) {
                editorInfo.contentMimeTypes = g;
            } else {
                if (editorInfo.extras == null) {
                    editorInfo.extras = new Bundle();
                }
                editorInfo.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", g);
                editorInfo.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", g);
            }
            o oVar = new o(this, 1);
            if (i6 >= 25) {
                eVar = new Q.d(onCreateInputConnection, oVar);
            } else {
                String[] strArr = Q.c.f2659a;
                if (i6 >= 25) {
                    stringArray = editorInfo.contentMimeTypes;
                } else {
                    Bundle bundle = editorInfo.extras;
                    if (bundle != null) {
                        stringArray = bundle.getStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        if (stringArray == null) {
                            stringArray = editorInfo.extras.getStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES");
                        }
                    }
                    if (strArr.length != 0) {
                        eVar = new Q.e(onCreateInputConnection, oVar);
                    }
                }
            }
            onCreateInputConnection = eVar;
        }
        return this.f5125o.c(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i6 = Build.VERSION.SDK_INT;
        boolean z5 = false;
        if (i6 < 31 && i6 >= 24 && dragEvent.getLocalState() == null && S.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (context instanceof ContextWrapper) {
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    activity = null;
                    break;
                }
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z5 = AbstractC1899E.a(dragEvent, this, activity);
            }
        }
        if (z5) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i6) {
        ClipData primaryClip;
        InterfaceC0071d interfaceC0071d;
        int i7;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 31 && S.g(this) != null && (i6 == 16908322 || i6 == 16908337)) {
            ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager == null) {
                primaryClip = null;
            } else {
                primaryClip = clipboardManager.getPrimaryClip();
            }
            if (primaryClip != null && primaryClip.getItemCount() > 0) {
                if (i8 >= 31) {
                    interfaceC0071d = new f(primaryClip, 1);
                } else {
                    C0072e c0072e = new C0072e();
                    c0072e.f2244l = primaryClip;
                    c0072e.f2245m = 1;
                    interfaceC0071d = c0072e;
                }
                if (i6 == 16908322) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
                interfaceC0071d.s(i7);
                S.l(this, interfaceC0071d.b());
            }
            return true;
        }
        return super.onTextContextMenuItem(i6);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        com.google.android.material.datepicker.c cVar = this.f5121k;
        if (cVar != null) {
            cVar.n();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i6) {
        super.setBackgroundResource(i6);
        com.google.android.material.datepicker.c cVar = this.f5121k;
        if (cVar != null) {
            cVar.o(i6);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(d.j0(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        this.f5125o.d(z5);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f5125o.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        com.google.android.material.datepicker.c cVar = this.f5121k;
        if (cVar != null) {
            cVar.t(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        com.google.android.material.datepicker.c cVar = this.f5121k;
        if (cVar != null) {
            cVar.u(mode);
        }
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i6) {
        super.setTextAppearance(context, i6);
        O o5 = this.f5122l;
        if (o5 != null) {
            o5.e(context, i6);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        C1896B c1896b;
        if (Build.VERSION.SDK_INT < 28 && (c1896b = this.f5123m) != null) {
            c1896b.f22339c = textClassifier;
        } else {
            super.setTextClassifier(textClassifier);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, R.k] */
    public AppCompatEditText(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, R.attr.editTextStyle);
        F0.a(context);
        E0.a(getContext(), this);
        com.google.android.material.datepicker.c cVar = new com.google.android.material.datepicker.c(this);
        this.f5121k = cVar;
        cVar.l(attributeSet, R.attr.editTextStyle);
        O o5 = new O(this);
        this.f5122l = o5;
        o5.d(attributeSet, R.attr.editTextStyle);
        o5.b();
        C1896B c1896b = new C1896B();
        c1896b.f22338b = this;
        this.f5123m = c1896b;
        this.f5124n = new Object();
        C1896B c1896b2 = new C1896B(this);
        this.f5125o = c1896b2;
        c1896b2.b(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        int inputType = super.getInputType();
        KeyListener a6 = c1896b2.a(keyListener);
        if (a6 == keyListener) {
            return;
        }
        super.setKeyListener(a6);
        super.setRawInputType(inputType);
        super.setFocusable(isFocusable);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        if (Build.VERSION.SDK_INT >= 28) {
            return super.getText();
        }
        return super.getEditableText();
    }
}
