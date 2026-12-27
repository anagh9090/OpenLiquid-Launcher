package com.luutinhit.launcher6;

import android.content.Intent;
import android.content.res.XmlResourceParser;
import android.view.View;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class J0 implements I2, r3 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f17069k;

    /* renamed from: l, reason: collision with root package name */
    public final Object f17070l;

    public /* synthetic */ J0(int i6, Object obj) {
        this.f17069k = i6;
        this.f17070l = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.luutinhit.launcher6.r3
    public boolean h(AbstractC1584i1 abstractC1584i1, View view, FolderIcon folderIcon) {
        switch (this.f17069k) {
            case 2:
                if (view instanceof Folder) {
                    Folder folder = (Folder) view;
                    if (folder.getInfo() == ((P0) this.f17070l) && folder.getInfo().f17266C) {
                        return true;
                    }
                }
                return false;
            case 3:
                if (abstractC1584i1 == this.f17070l) {
                    return true;
                }
                return false;
            case 4:
                if (view instanceof InterfaceC1640q0) {
                    ((Workspace) this.f17070l).f17489d1.f17978l.remove((InterfaceC1640q0) view);
                    return false;
                }
                return false;
            default:
                boolean z5 = abstractC1584i1 instanceof W2;
                HashSet hashSet = (HashSet) this.f17070l;
                if (z5 && (view instanceof BubbleTextView) && hashSet.contains(abstractC1584i1)) {
                    ((BubbleTextView) view).o0(false);
                } else if ((view instanceof R2) && (abstractC1584i1 instanceof C1557b2) && hashSet.contains(abstractC1584i1)) {
                    ((R2) view).r();
                }
                return false;
        }
    }

    @Override // com.luutinhit.launcher6.I2
    public void j(RunnableC1550a runnableC1550a) {
        W2 w22;
        FolderIcon folderIcon = (FolderIcon) this.f17070l;
        AbstractC1584i1 abstractC1584i1 = folderIcon.j1;
        if (abstractC1584i1 instanceof C1558c) {
            w22 = ((C1558c) abstractC1584i1).i();
            w22.f18363q = 1;
            w22.f18364r = 1;
        } else {
            w22 = (W2) abstractC1584i1;
        }
        Folder folder = folderIcon.f16888R0;
        folder.f16847P = w22;
        folder.f16843L = folder.f16875u.x0();
        folder.f16849R = true;
        folder.f16851T = true;
        folder.f16872r.f17979m.add(folder);
        folderIcon.f16887Q0.openFolder(folderIcon);
    }

    public J0(C1565d2 c1565d2, int i6) {
        ArrayList arrayList;
        this.f17069k = 1;
        if (i6 == 0) {
            arrayList = new ArrayList();
        } else {
            ArrayList arrayList2 = new ArrayList();
            XmlResourceParser xml = c1565d2.f17995a.getResources().getXml(i6);
            try {
                C1594l.b(xml, "resolve");
                int depth = xml.getDepth();
                while (true) {
                    int next = xml.next();
                    if (next == 3 && xml.getDepth() <= depth) {
                        break;
                    }
                    if (next == 1) {
                        break;
                    } else if (next == 2 && "favorite".equals(xml.getName())) {
                        arrayList2.add(Intent.parseUri(C1594l.e(xml, "uri"), 0));
                    }
                }
            } catch (IOException | URISyntaxException | XmlPullParserException unused) {
            } catch (Throwable th) {
                xml.close();
                throw th;
            }
            xml.close();
            arrayList = arrayList2;
        }
        this.f17070l = arrayList;
    }
}
