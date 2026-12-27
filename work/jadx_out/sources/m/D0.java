package m;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.google.android.gms.internal.ads.Up;
import com.google.android.renderscript.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class D0 extends S.a implements View.OnClickListener {

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ int f22354H = 0;

    /* renamed from: A, reason: collision with root package name */
    public ColorStateList f22355A;

    /* renamed from: B, reason: collision with root package name */
    public int f22356B;

    /* renamed from: C, reason: collision with root package name */
    public int f22357C;

    /* renamed from: D, reason: collision with root package name */
    public int f22358D;

    /* renamed from: E, reason: collision with root package name */
    public int f22359E;

    /* renamed from: F, reason: collision with root package name */
    public int f22360F;

    /* renamed from: G, reason: collision with root package name */
    public int f22361G;

    /* renamed from: r, reason: collision with root package name */
    public final int f22362r;

    /* renamed from: s, reason: collision with root package name */
    public final int f22363s;

    /* renamed from: t, reason: collision with root package name */
    public final LayoutInflater f22364t;

    /* renamed from: u, reason: collision with root package name */
    public final SearchView f22365u;

    /* renamed from: v, reason: collision with root package name */
    public final SearchableInfo f22366v;

    /* renamed from: w, reason: collision with root package name */
    public final Context f22367w;

    /* renamed from: x, reason: collision with root package name */
    public final WeakHashMap f22368x;

    /* renamed from: y, reason: collision with root package name */
    public final int f22369y;

    /* renamed from: z, reason: collision with root package name */
    public int f22370z;

    public D0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f3011l = true;
        this.f3012m = null;
        this.f3010k = false;
        this.f3013n = -1;
        this.f3014o = new M3.a(this);
        this.f3015p = new E0.g(1, this);
        this.f22363s = suggestionRowLayout;
        this.f22362r = suggestionRowLayout;
        this.f22364t = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f22370z = 1;
        this.f22356B = -1;
        this.f22357C = -1;
        this.f22358D = -1;
        this.f22359E = -1;
        this.f22360F = -1;
        this.f22361G = -1;
        this.f22365u = searchView;
        this.f22366v = searchableInfo;
        this.f22369y = searchView.getSuggestionCommitIconResId();
        this.f22367w = context;
        this.f22368x = weakHashMap;
    }

    public static String r(Cursor cursor, int i6) {
        if (i6 == -1) {
            return null;
        }
        try {
            return cursor.getString(i6);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    @Override // S.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, Cursor cursor) {
        int i6;
        Drawable j6;
        Drawable j7;
        Drawable.ConstantState constantState;
        ActivityInfo activityInfo;
        int iconResource;
        String str;
        C0 c02 = (C0) view.getTag();
        int i7 = this.f22361G;
        if (i7 != -1) {
            i6 = cursor.getInt(i7);
        } else {
            i6 = 0;
        }
        TextView textView = c02.f22349a;
        if (textView != null) {
            String r5 = r(cursor, this.f22356B);
            textView.setText(r5);
            if (TextUtils.isEmpty(r5)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
        }
        Context context = this.f22367w;
        TextView textView2 = c02.f22350b;
        if (textView2 != null) {
            String r6 = r(cursor, this.f22358D);
            if (r6 != null) {
                if (this.f22355A == null) {
                    TypedValue typedValue = new TypedValue();
                    context.getTheme().resolveAttribute(R.attr.textColorSearchUrl, typedValue, true);
                    this.f22355A = context.getResources().getColorStateList(typedValue.resourceId);
                }
                SpannableString spannableString = new SpannableString(r6);
                spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.f22355A, null), 0, r6.length(), 33);
                str = spannableString;
            } else {
                str = r(cursor, this.f22357C);
            }
            if (TextUtils.isEmpty(str)) {
                if (textView != null) {
                    textView.setSingleLine(false);
                    textView.setMaxLines(2);
                }
            } else if (textView != null) {
                textView.setSingleLine(true);
                textView.setMaxLines(1);
            }
            textView2.setText(str);
            if (TextUtils.isEmpty(str)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
            }
        }
        ImageView imageView = c02.f22351c;
        if (imageView != null) {
            int i8 = this.f22359E;
            if (i8 == -1) {
                j7 = null;
            } else {
                j7 = j(cursor.getString(i8));
                if (j7 == null) {
                    ComponentName searchActivity = this.f22366v.getSearchActivity();
                    String flattenToShortString = searchActivity.flattenToShortString();
                    WeakHashMap weakHashMap = this.f22368x;
                    if (weakHashMap.containsKey(flattenToShortString)) {
                        Drawable.ConstantState constantState2 = (Drawable.ConstantState) weakHashMap.get(flattenToShortString);
                        if (constantState2 == null) {
                            j7 = null;
                        } else {
                            j7 = constantState2.newDrawable(context.getResources());
                        }
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            activityInfo = packageManager.getActivityInfo(searchActivity, 128);
                            iconResource = activityInfo.getIconResource();
                        } catch (PackageManager.NameNotFoundException e) {
                            e.toString();
                        }
                        if (iconResource != 0) {
                            Drawable drawable = packageManager.getDrawable(searchActivity.getPackageName(), iconResource, activityInfo.applicationInfo);
                            if (drawable == null) {
                                searchActivity.flattenToShortString();
                            } else {
                                j7 = drawable;
                                if (j7 != null) {
                                    constantState = null;
                                } else {
                                    constantState = j7.getConstantState();
                                }
                                weakHashMap.put(flattenToShortString, constantState);
                            }
                        }
                        j7 = null;
                        if (j7 != null) {
                        }
                        weakHashMap.put(flattenToShortString, constantState);
                    }
                    if (j7 == null) {
                        j7 = context.getPackageManager().getDefaultActivityIcon();
                    }
                }
            }
            imageView.setImageDrawable(j7);
            if (j7 == null) {
                imageView.setVisibility(4);
            } else {
                imageView.setVisibility(0);
                j7.setVisible(false, false);
                j7.setVisible(true, false);
            }
        }
        ImageView imageView2 = c02.f22352d;
        if (imageView2 != null) {
            int i9 = this.f22360F;
            if (i9 == -1) {
                j6 = null;
            } else {
                j6 = j(cursor.getString(i9));
            }
            imageView2.setImageDrawable(j6);
            if (j6 == null) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                j6.setVisible(false, false);
                j6.setVisible(true, false);
            }
        }
        int i10 = this.f22370z;
        ImageView imageView3 = c02.e;
        if (i10 != 2 && (i10 != 1 || (i6 & 1) == 0)) {
            imageView3.setVisibility(8);
            return;
        }
        imageView3.setVisibility(0);
        imageView3.setTag(textView.getText());
        imageView3.setOnClickListener(this);
    }

    @Override // S.a
    public final void b(Cursor cursor) {
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f22356B = cursor.getColumnIndex("suggest_text_1");
                this.f22357C = cursor.getColumnIndex("suggest_text_2");
                this.f22358D = cursor.getColumnIndex("suggest_text_2_url");
                this.f22359E = cursor.getColumnIndex("suggest_icon_1");
                this.f22360F = cursor.getColumnIndex("suggest_icon_2");
                this.f22361G = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // S.a
    public final String e(Cursor cursor) {
        String r5;
        String r6;
        if (cursor != null) {
            String r7 = r(cursor, cursor.getColumnIndex("suggest_intent_query"));
            if (r7 != null) {
                return r7;
            }
            SearchableInfo searchableInfo = this.f22366v;
            if (searchableInfo.shouldRewriteQueryFromData() && (r6 = r(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
                return r6;
            }
            if (searchableInfo.shouldRewriteQueryFromText() && (r5 = r(cursor, cursor.getColumnIndex("suggest_text_1"))) != null) {
                return r5;
            }
            return null;
        }
        return null;
    }

    @Override // S.a
    public final View f(ViewGroup viewGroup) {
        View inflate = this.f22364t.inflate(this.f22362r, viewGroup, false);
        inflate.setTag(new C0(inflate));
        ((ImageView) inflate.findViewById(R.id.edit_query)).setImageResource(this.f22369y);
        return inflate;
    }

    @Override // S.a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i6, view, viewGroup);
        } catch (RuntimeException e) {
            View inflate = this.f22364t.inflate(this.f22363s, viewGroup, false);
            if (inflate != null) {
                ((C0) inflate.getTag()).f22349a.setText(e.toString());
            }
            return inflate;
        }
    }

    @Override // S.a, android.widget.Adapter
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i6, view, viewGroup);
        } catch (RuntimeException e) {
            View f6 = f(viewGroup);
            ((C0) f6.getTag()).f22349a.setText(e.toString());
            return f6;
        }
    }

    public final Drawable h(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f22367w.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException(Up.k(uri, "Single path segment is not a resource ID: "));
                        }
                    } else if (size == 2) {
                        parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException(Up.k(uri, "More than two path segments: "));
                    }
                    if (parseInt != 0) {
                        return resourcesForApplication.getDrawable(parseInt);
                    }
                    throw new FileNotFoundException(Up.k(uri, "No resource found for: "));
                }
                throw new FileNotFoundException(Up.k(uri, "No path: "));
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException(Up.k(uri, "No package found for authority: "));
            }
        }
        throw new FileNotFoundException(Up.k(uri, "No authority: "));
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable j(String str) {
        Drawable newDrawable;
        Drawable newDrawable2;
        WeakHashMap weakHashMap = this.f22368x;
        Context context = this.f22367w;
        Drawable drawable = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int parseInt = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + "/" + parseInt;
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(str2);
                if (constantState == null) {
                    newDrawable2 = null;
                } else {
                    newDrawable2 = constantState.newDrawable();
                }
                if (newDrawable2 != null) {
                    return newDrawable2;
                }
                Drawable drawable2 = context.getDrawable(parseInt);
                if (drawable2 != null) {
                    weakHashMap.put(str2, drawable2.getConstantState());
                }
                return drawable2;
            } catch (Resources.NotFoundException unused) {
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) weakHashMap.get(str);
                if (constantState2 == null) {
                    newDrawable = null;
                } else {
                    newDrawable = constantState2.newDrawable();
                }
                if (newDrawable != null) {
                    return newDrawable;
                }
                Uri parse = Uri.parse(str);
                try {
                } catch (FileNotFoundException e) {
                    Objects.toString(parse);
                    e.getMessage();
                }
                if ("android.resource".equals(parse.getScheme())) {
                    try {
                        drawable = h(parse);
                        if (drawable != null) {
                            weakHashMap.put(str, drawable.getConstantState());
                        }
                    } catch (Resources.NotFoundException unused3) {
                        throw new FileNotFoundException("Resource does not exist: " + parse);
                    }
                } else {
                    InputStream openInputStream = context.getContentResolver().openInputStream(parse);
                    if (openInputStream != null) {
                        try {
                            drawable = Drawable.createFromStream(openInputStream, null);
                            if (drawable != null) {
                            }
                        } finally {
                            try {
                                openInputStream.close();
                            } catch (IOException unused4) {
                                parse.toString();
                            }
                        }
                    } else {
                        throw new FileNotFoundException("Failed to open " + parse);
                    }
                }
            }
        }
        return drawable;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        Bundle bundle;
        super.notifyDataSetChanged();
        Cursor cursor = this.f3012m;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        Bundle bundle;
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f3012m;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f22365u.r((CharSequence) tag);
        }
    }

    public final Cursor q(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        fragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f22367w.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }
}
