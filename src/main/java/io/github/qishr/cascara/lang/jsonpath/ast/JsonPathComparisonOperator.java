// # License & Terms
//
// This file is part of **Cascara**.
//
// **Cascara** is free software: you can redistribute it and/or modify
// it under the terms of the GNU General Public License as published by
// the Free Software Foundation, either version 3 of the License, or
// (at your option) any later version.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
// GNU General Public License for more details.
//
// You should have received a copy of the GNU General Public License
// along with this program. If not, see <https://www.gnu.org/licenses/>.
//
// ---
//
// ## Special Runtime Exception
//
// As a special exception, the copyright holders of this library give you
// permission to link this library with independent modules to produce an
// executable, regardless of the license terms of these independent modules,
// and to copy and distribute the resulting executable under terms of your
// choice, provided that you also meet, for each linked independent module,
// the terms and conditions of the license of that module.
//
// An independent module is a module which is not derived from or based on
// this library. If you modify this library, you may extend this exception
// to your version of the library, but you are not obligated to do so. If
// you do not wish to do so, delete this exception statement from your
// version.


package io.github.qishr.cascara.lang.jsonpath.ast;

import java.net.URI;
import java.util.List;

import io.github.qishr.cascara.common.lang.ast.AstNode;
import io.github.qishr.cascara.common.lang.ast.CommentAstNode;
import io.github.qishr.cascara.lang.jsonpath.token.JsonPathTokenType;

public enum JsonPathComparisonOperator implements AstNode {
    EQ, NE, LT, LE, GT, GE, REGEX;

    public static JsonPathComparisonOperator fromToken(JsonPathTokenType type) {
        return switch (type) {
            case OP_EQ -> EQ;
            case OP_NE -> NE;
            case OP_LT -> LT;
            case OP_LE -> LE;
            case OP_GT -> GT;
            case OP_GE -> GE;
            case OP_REGEX -> REGEX;
            default -> throw new IllegalArgumentException("Not a comparison operator: " + type);
        };
    }

    @Override
    public int getStartLine() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStartLine'");
    }

    @Override
    public int getStartColumn() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStartColumn'");
    }

    @Override
    public int getEndLine() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEndLine'");
    }

    @Override
    public int getEndColumn() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEndColumn'");
    }

    @Override
    public URI getOriginUri() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getUri'");
    }

    @Override
    public List<? extends AstNode> getChildren() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getChildren'");
    }

    @Override
    public List<CommentAstNode> getComments() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getComments'");
    }
}
