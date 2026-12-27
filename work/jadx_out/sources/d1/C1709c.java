package d1;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import t1.C2123b;

/* renamed from: d1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1709c implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21054a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f21055b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f21056c;

    public /* synthetic */ C1709c(int i6, Object obj, Object obj2) {
        this.f21054a = i6;
        this.f21056c = obj;
        this.f21055b = obj2;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [d1.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, d1.a] */
    @Override // d1.s
    public final r a(Object obj, int i6, int i7, X0.i iVar) {
        Resources resources;
        r a6;
        Uri uri;
        switch (this.f21054a) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new r(new r1.d(uri2), this.f21055b.m((AssetManager) this.f21056c, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) iVar.c(i1.d.f21838b);
                if (theme != null) {
                    resources = theme.getResources();
                } else {
                    resources = ((Context) this.f21056c).getResources();
                }
                return new r(new r1.d(num), new C1712f(theme, resources, this.f21055b, num.intValue()));
            case 2:
                ArrayList arrayList = (ArrayList) this.f21056c;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                X0.f fVar = null;
                for (int i8 = 0; i8 < size; i8++) {
                    s sVar = (s) arrayList.get(i8);
                    if (sVar.b(obj) && (a6 = sVar.a(obj, i6, i7, iVar)) != null) {
                        arrayList2.add(a6.f21086c);
                        fVar = a6.f21084a;
                    }
                }
                if (arrayList2.isEmpty() || fVar == null) {
                    return null;
                }
                return new r(fVar, new w(arrayList2, (C2123b) this.f21055b));
            case 3:
                Integer num2 = (Integer) obj;
                Resources resources2 = (Resources) this.f21055b;
                try {
                    uri = Uri.parse("android.resource://" + resources2.getResourcePackageName(num2.intValue()) + '/' + resources2.getResourceTypeName(num2.intValue()) + '/' + resources2.getResourceEntryName(num2.intValue()));
                } catch (Resources.NotFoundException unused) {
                    Log.isLoggable("ResourceLoader", 5);
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((s) this.f21056c).a(uri, i6, i7, iVar);
            default:
                Uri uri3 = (Uri) obj;
                List<String> pathSegments = uri3.getPathSegments();
                int size2 = pathSegments.size();
                s sVar2 = (s) this.f21055b;
                r rVar = null;
                if (size2 == 1) {
                    try {
                        int parseInt = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (parseInt == 0) {
                            if (Log.isLoggable("ResourceUriLoader", 5)) {
                                uri3.toString();
                            }
                        } else {
                            rVar = sVar2.a(Integer.valueOf(parseInt), i6, i7, iVar);
                        }
                        return rVar;
                    } catch (NumberFormatException unused2) {
                        if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Objects.toString(uri3);
                            return rVar;
                        }
                        return rVar;
                    }
                }
                if (pathSegments.size() == 2) {
                    List<String> pathSegments2 = uri3.getPathSegments();
                    String str = pathSegments2.get(0);
                    String str2 = pathSegments2.get(1);
                    Context context = (Context) this.f21056c;
                    int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
                    if (identifier == 0) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return null;
                        }
                        uri3.toString();
                        return null;
                    }
                    return sVar2.a(Integer.valueOf(identifier), i6, i7, iVar);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                uri3.toString();
                return null;
        }
    }

    @Override // d1.s
    public final boolean b(Object obj) {
        switch (this.f21054a) {
            case 0:
                Uri uri = (Uri) obj;
                if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
                    return false;
                }
                return true;
            case 1:
                return true;
            case 2:
                ArrayList arrayList = (ArrayList) this.f21056c;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    if (((s) obj2).b(obj)) {
                        return true;
                    }
                }
                return false;
            case 3:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                if ("android.resource".equals(uri2.getScheme()) && ((Context) this.f21056c).getPackageName().equals(uri2.getAuthority())) {
                    return true;
                }
                return false;
        }
    }

    public String toString() {
        switch (this.f21054a) {
            case 2:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f21056c).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public C1709c(Resources resources, s sVar) {
        this.f21054a = 3;
        this.f21055b = resources;
        this.f21056c = sVar;
    }

    public C1709c(Context context, InterfaceC1713g interfaceC1713g) {
        this.f21054a = 1;
        this.f21056c = context.getApplicationContext();
        this.f21055b = interfaceC1713g;
    }

    public C1709c(Context context, s sVar) {
        this.f21054a = 4;
        this.f21056c = context.getApplicationContext();
        this.f21055b = sVar;
    }
}
