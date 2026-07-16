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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import io.github.qishr.cascara.common.lang.ast.AstNode;
import io.github.qishr.cascara.common.lang.ast.CommentAstNode;

public abstract class JsonPathNode implements AstNode {

    protected int startLine;
    protected int startColumn;
    protected int endLine;
    protected int endColumn;
    protected URI originUri;
    protected URI schemaUri;

    protected final List<JsonPathNode> children = new ArrayList<>();
    protected final List<CommentAstNode> comments = new ArrayList<>();

    @Override
    public int getStartLine() { return startLine; }

    @Override
    public int getStartColumn() { return startColumn; }

    @Override
    public int getEndLine() { return endLine; }

    @Override
    public int getEndColumn() { return endColumn; }

    @Override
    public URI getOriginUri() { return originUri; }

    @Override
    public List<JsonPathNode> getChildren() {
        return Collections.unmodifiableList(children);
    }

    @Override
    public List<CommentAstNode> getComments() {
        return Collections.unmodifiableList(comments);
    }

    public void addChild(JsonPathNode node) {
        if (node != null) children.add(node);
    }

    public void setLocation(int startLine, int startColumn, int endLine, int endColumn, URI uri) {
        this.startLine = startLine;
        this.startColumn = startColumn;
        this.endLine = endLine;
        this.endColumn = endColumn;
        this.originUri = uri;
    }

    @Override
    public String getString() {
        return this.toString();
    }

    public URI getSchemaUri() {
        return schemaUri;
    }

    public void setSchemaUri(URI schemaUri) {
        this.schemaUri = schemaUri;
    }

}
