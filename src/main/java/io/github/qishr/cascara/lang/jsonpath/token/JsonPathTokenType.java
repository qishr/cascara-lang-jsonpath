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


package io.github.qishr.cascara.lang.jsonpath.token;

import io.github.qishr.cascara.common.lang.token.TokenCategory;
import io.github.qishr.cascara.common.lang.token.TokenType;

public enum JsonPathTokenType implements TokenType {
    ROOT("$", TokenCategory.SYMBOL),
    CURRENT("@", TokenCategory.SYMBOL),

    DOT(".", TokenCategory.SYMBOL),
    RECURSIVE_DESCENT("..", TokenCategory.SYMBOL),

    WILDCARD("*", TokenCategory.SYMBOL),

    BRACKET_OPEN("[", TokenCategory.DELIMITER),
    BRACKET_CLOSE("]", TokenCategory.DELIMITER),
    PAREN_OPEN("(", TokenCategory.DELIMITER),
    PAREN_CLOSE(")", TokenCategory.DELIMITER),

    COMMA(",", TokenCategory.DELIMITER),
    COLON(":", TokenCategory.DELIMITER),

    IDENTIFIER("identifier", TokenCategory.IDENTIFIER),
    STRING("string", TokenCategory.STRING),
    NUMBER("number", TokenCategory.NUMBER),

    FILTER("?", TokenCategory.OPERATOR),

    OP_EQ("==", TokenCategory.OPERATOR),
    OP_NE("!=", TokenCategory.OPERATOR),
    OP_LT("<", TokenCategory.OPERATOR),
    OP_GT(">", TokenCategory.OPERATOR),
    OP_LE("<=", TokenCategory.OPERATOR),
    OP_GE(">=", TokenCategory.OPERATOR),
    OP_REGEX("=~", TokenCategory.OPERATOR),

    OP_AND("&&", TokenCategory.OPERATOR),
    OP_OR("||", TokenCategory.OPERATOR),
    OP_NOT("!", TokenCategory.OPERATOR),

    EOF("eof", TokenCategory.INTERNAL);

    private final String id;
    private final TokenCategory category;

    JsonPathTokenType(String id, TokenCategory category) {
        this.id = id;
        this.category = category;
    }

    @Override public String getId() { return id; }
    @Override public TokenCategory getCategory() { return category; }
}
