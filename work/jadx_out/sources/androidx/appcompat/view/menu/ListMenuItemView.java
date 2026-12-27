package androidx.appcompat.view.menu;

import O.S;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.google.android.renderscript.R;
import f.AbstractC1735a;
import g2.e;
import java.util.WeakHashMap;
import l.MenuC1884k;
import l.m;
import l.x;

/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements x, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: A, reason: collision with root package name */
    public boolean f5029A;

    /* renamed from: k, reason: collision with root package name */
    public m f5030k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f5031l;

    /* renamed from: m, reason: collision with root package name */
    public RadioButton f5032m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f5033n;

    /* renamed from: o, reason: collision with root package name */
    public CheckBox f5034o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f5035p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f5036q;

    /* renamed from: r, reason: collision with root package name */
    public ImageView f5037r;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f5038s;

    /* renamed from: t, reason: collision with root package name */
    public final Drawable f5039t;

    /* renamed from: u, reason: collision with root package name */
    public final int f5040u;

    /* renamed from: v, reason: collision with root package name */
    public final Context f5041v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5042w;

    /* renamed from: x, reason: collision with root package name */
    public final Drawable f5043x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f5044y;

    /* renamed from: z, reason: collision with root package name */
    public LayoutInflater f5045z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e E5 = e.E(getContext(), attributeSet, AbstractC1735a.f21344s, R.attr.listMenuViewStyle);
        this.f5039t = E5.t(5);
        TypedArray typedArray = (TypedArray) E5.f21498m;
        this.f5040u = typedArray.getResourceId(1, -1);
        this.f5042w = typedArray.getBoolean(7, false);
        this.f5041v = context;
        this.f5043x = E5.t(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f5044y = obtainStyledAttributes.hasValue(0);
        E5.G();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f5045z == null) {
            this.f5045z = LayoutInflater.from(getContext());
        }
        return this.f5045z;
    }

    private void setSubMenuArrowVisible(boolean z5) {
        int i6;
        ImageView imageView = this.f5036q;
        if (imageView != null) {
            if (z5) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView.setVisibility(i6);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f5037r;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f5037r.getLayoutParams();
            rect.top = this.f5037r.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
    @Override // l.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(m mVar) {
        int i6;
        boolean z5;
        char c6;
        int i7;
        String sb;
        boolean z6;
        char c7;
        char c8;
        this.f5030k = mVar;
        int i8 = 0;
        if (mVar.isVisible()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        setTitle(mVar.f22225o);
        setCheckable(mVar.isCheckable());
        if (mVar.f22234x.o()) {
            if (mVar.f22234x.n()) {
                c8 = mVar.f22230t;
            } else {
                c8 = mVar.f22228r;
            }
            if (c8 != 0) {
                z5 = true;
                mVar.f22234x.n();
                if (z5) {
                    m mVar2 = this.f5030k;
                    if (mVar2.f22234x.o()) {
                        if (mVar2.f22234x.n()) {
                            c7 = mVar2.f22230t;
                        } else {
                            c7 = mVar2.f22228r;
                        }
                        if (c7 != 0) {
                            z6 = true;
                        }
                    }
                    z6 = false;
                }
                i8 = 8;
                if (i8 == 0) {
                    TextView textView = this.f5035p;
                    m mVar3 = this.f5030k;
                    if (mVar3.f22234x.n()) {
                        c6 = mVar3.f22230t;
                    } else {
                        c6 = mVar3.f22228r;
                    }
                    if (c6 == 0) {
                        sb = "";
                    } else {
                        MenuC1884k menuC1884k = mVar3.f22234x;
                        Resources resources = menuC1884k.f22189k.getResources();
                        StringBuilder sb2 = new StringBuilder();
                        if (ViewConfiguration.get(menuC1884k.f22189k).hasPermanentMenuKey()) {
                            sb2.append(resources.getString(R.string.abc_prepend_shortcut_label));
                        }
                        if (menuC1884k.n()) {
                            i7 = mVar3.f22231u;
                        } else {
                            i7 = mVar3.f22229s;
                        }
                        m.c(i7, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label), sb2);
                        m.c(i7, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label), sb2);
                        m.c(i7, 2, resources.getString(R.string.abc_menu_alt_shortcut_label), sb2);
                        m.c(i7, 1, resources.getString(R.string.abc_menu_shift_shortcut_label), sb2);
                        m.c(i7, 4, resources.getString(R.string.abc_menu_sym_shortcut_label), sb2);
                        m.c(i7, 8, resources.getString(R.string.abc_menu_function_shortcut_label), sb2);
                        if (c6 != '\b') {
                            if (c6 != '\n') {
                                if (c6 != ' ') {
                                    sb2.append(c6);
                                } else {
                                    sb2.append(resources.getString(R.string.abc_menu_space_shortcut_label));
                                }
                            } else {
                                sb2.append(resources.getString(R.string.abc_menu_enter_shortcut_label));
                            }
                        } else {
                            sb2.append(resources.getString(R.string.abc_menu_delete_shortcut_label));
                        }
                        sb = sb2.toString();
                    }
                    textView.setText(sb);
                }
                if (this.f5035p.getVisibility() != i8) {
                    this.f5035p.setVisibility(i8);
                }
                setIcon(mVar.getIcon());
                setEnabled(mVar.isEnabled());
                setSubMenuArrowVisible(mVar.hasSubMenu());
                setContentDescription(mVar.f22208A);
            }
        }
        z5 = false;
        mVar.f22234x.n();
        if (z5) {
        }
        i8 = 8;
        if (i8 == 0) {
        }
        if (this.f5035p.getVisibility() != i8) {
        }
        setIcon(mVar.getIcon());
        setEnabled(mVar.isEnabled());
        setSubMenuArrowVisible(mVar.hasSubMenu());
        setContentDescription(mVar.f22208A);
    }

    @Override // l.x
    public m getItemData() {
        return this.f5030k;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = S.f2213a;
        setBackground(this.f5039t);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f5033n = textView;
        int i6 = this.f5040u;
        if (i6 != -1) {
            textView.setTextAppearance(this.f5041v, i6);
        }
        this.f5035p = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f5036q = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f5043x);
        }
        this.f5037r = (ImageView) findViewById(R.id.group_divider);
        this.f5038s = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        if (this.f5031l != null && this.f5042w) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f5031l.getLayoutParams();
            int i8 = layoutParams.height;
            if (i8 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i8;
            }
        }
        super.onMeasure(i6, i7);
    }

    public void setCheckable(boolean z5) {
        CompoundButton compoundButton;
        View view;
        if (z5 || this.f5032m != null || this.f5034o != null) {
            if ((this.f5030k.f22215H & 4) != 0) {
                if (this.f5032m == null) {
                    RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                    this.f5032m = radioButton;
                    LinearLayout linearLayout = this.f5038s;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.f5032m;
                view = this.f5034o;
            } else {
                if (this.f5034o == null) {
                    CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                    this.f5034o = checkBox;
                    LinearLayout linearLayout2 = this.f5038s;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.f5034o;
                view = this.f5032m;
            }
            if (z5) {
                compoundButton.setChecked(this.f5030k.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox2 = this.f5034o;
            if (checkBox2 != null) {
                checkBox2.setVisibility(8);
            }
            RadioButton radioButton2 = this.f5032m;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z5) {
        CompoundButton compoundButton;
        if ((this.f5030k.f22215H & 4) != 0) {
            if (this.f5032m == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f5032m = radioButton;
                LinearLayout linearLayout = this.f5038s;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f5032m;
        } else {
            if (this.f5034o == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f5034o = checkBox;
                LinearLayout linearLayout2 = this.f5038s;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f5034o;
        }
        compoundButton.setChecked(z5);
    }

    public void setForceShowIcon(boolean z5) {
        this.f5029A = z5;
        this.f5042w = z5;
    }

    public void setGroupDividerEnabled(boolean z5) {
        int i6;
        ImageView imageView = this.f5037r;
        if (imageView != null) {
            if (!this.f5044y && z5) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            imageView.setVisibility(i6);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f5030k.f22234x.getClass();
        boolean z5 = this.f5029A;
        if (z5 || this.f5042w) {
            ImageView imageView = this.f5031l;
            if (imageView != null || drawable != null || this.f5042w) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                    this.f5031l = imageView2;
                    LinearLayout linearLayout = this.f5038s;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable == null && !this.f5042w) {
                    this.f5031l.setVisibility(8);
                    return;
                }
                ImageView imageView3 = this.f5031l;
                if (!z5) {
                    drawable = null;
                }
                imageView3.setImageDrawable(drawable);
                if (this.f5031l.getVisibility() != 0) {
                    this.f5031l.setVisibility(0);
                }
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.f5033n.setText(charSequence);
            if (this.f5033n.getVisibility() != 0) {
                this.f5033n.setVisibility(0);
                return;
            }
            return;
        }
        if (this.f5033n.getVisibility() != 8) {
            this.f5033n.setVisibility(8);
        }
    }
}
