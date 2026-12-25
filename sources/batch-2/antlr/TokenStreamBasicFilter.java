package antlr;

import antlr.collections.impl.BitSet;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class TokenStreamBasicFilter implements TokenStream {
    protected BitSet discardMask = new BitSet();
    protected TokenStream input;

    public void discard(int i) {
        this.discardMask.add(i);
    }

    public void discard(BitSet bitSet) {
        this.discardMask = bitSet;
    }

    @Override // antlr.TokenStream
    public Token nextToken() {
        Token tokenNextToken = this.input.nextToken();
        while (tokenNextToken != null && this.discardMask.member(tokenNextToken.getType())) {
            tokenNextToken = this.input.nextToken();
        }
        return tokenNextToken;
    }

    public TokenStreamBasicFilter(TokenStream tokenStream) {
        this.input = tokenStream;
    }
}
