package antlr;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class BlockContext {
    int altNum;
    AlternativeBlock block;
    BlockEndElement blockEnd;

    BlockContext() {
    }

    public Alternative currentAlt() {
        return (Alternative) this.block.alternatives.elementAt(this.altNum);
    }

    public void addAlternativeElement(AlternativeElement alternativeElement) {
        currentAlt().addElement(alternativeElement);
    }

    public AlternativeElement currentElement() {
        return currentAlt().tail;
    }
}
