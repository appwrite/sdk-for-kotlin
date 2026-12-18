package io.appwrite.services

import io.appwrite.Client
import io.appwrite.enums.*
import io.appwrite.exceptions.AppwriteException
import io.appwrite.extensions.classOf
import io.appwrite.models.*
import okhttp3.Cookie
import okhttp3.HttpUrl
import okhttp3.HttpUrl.Companion.toHttpUrl
import java.io.File

/**
 * The Sandboxes service allows you to create isolated workspaces that run commands and hold files.
 */
class Sandboxes(client: Client) : Service(client) {
    /**
     * List the sandboxes of the project. URLs are left out of the list; get a sandbox to read its URL.
     *
     * @param queries Array of query strings generated using the Query class provided by the SDK. [Learn more about queries](https://appwrite.io/docs/queries). Maximum of 100 queries are allowed, each 4096 characters long. You may filter on the following attributes: image, specification, status
     * @param total When set to false, the total count returned will be 0 and will not be calculated.
     * @return [io.appwrite.models.SandboxList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun list(
        queries: List<String>? = null,
        total: Boolean? = null,
    ): io.appwrite.models.SandboxList {
        val apiPath = "/sandboxes"
        val apiParams = mutableMapOf<String, Any?>(
            "queries" to queries,
            "total" to total,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxList = {
            io.appwrite.models.SandboxList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxList::class.java,
            converter,
        )
    }

    /**
     * Create an isolated sandbox and wait until it is ready. Every sandbox runs the same prepared image, with Node.js, Bun, Deno, Python, Go and Rust installed through mise, and the Appwrite CLI, git, gh and common build tools. Then run commands in it with create execution, manage its files, and start background processes and terminals. Variables are set in the environment of everything the sandbox runs. A sandbox is stopped after `idleTimeout` seconds without traffic: its files, including packages installed anywhere in it, are saved and the sandbox starts again on the next call that uses it. Running processes do not survive a stop.
     *
     * @param sandboxId Sandbox ID. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @param specification CPU and memory size of the sandbox. Your plan sets which sizes are available, as it does for functions.
     * @param timeout Maximum duration of one request to the sandbox URL, in seconds. 0 means no limit. Defaults to 300.
     * @param idleTimeout Seconds without traffic after which the sandbox is stopped. Your plan sets the maximum. Defaults to 900.
     * @param variables Environment variables every command, process and terminal in the sandbox inherits, as an object of names to string values. Names use letters, digits and underscores, cannot start with a digit or `SANDBOX_`, and at most 100 are allowed. Variables are stored encrypted, to set again when the sandbox starts after a stop, and never returned.
     * @return [io.appwrite.models.Sandbox]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun create(
        sandboxId: String,
        specification: String? = null,
        timeout: Long? = null,
        idleTimeout: Long? = null,
        variables: Map<String, Any?>? = null,
    ): io.appwrite.models.Sandbox {
        val apiPath = "/sandboxes"
        val apiParams = mutableMapOf<String, Any?>(
            "sandboxId" to sandboxId,
            "specification" to specification,
            "timeout" to timeout,
            "idleTimeout" to idleTimeout,
            "variables" to variables,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Sandbox = {
            io.appwrite.models.Sandbox.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Sandbox::class.java,
            converter,
        )
    }

    /**
     * Get a sandbox by its unique ID, including its current status and URL. A sandbox removed by its idle timeout is no longer found.
     *
     * @param sandboxId Sandbox ID.
     * @return [io.appwrite.models.Sandbox]
     */
    @Throws(AppwriteException::class)
    suspend fun get(
        sandboxId: String,
    ): io.appwrite.models.Sandbox {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Sandbox = {
            io.appwrite.models.Sandbox.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Sandbox::class.java,
            converter,
        )
    }

    /**
     * Delete a sandbox, running or stopped. Its URL and the URLs of its exposed ports stop working immediately, and its files are discarded: a stopped sandbox's saved files can no longer be started from.
     *
     * @param sandboxId Sandbox ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun delete(
        sandboxId: String,
    ): Any {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Run a shell command in a sandbox and wait for it to exit. The command runs through `/bin/sh -c` in the workspace directory, with the sandbox's variables. One execution runs at a time per sandbox; for commands that should run alongside each other, keep running, or stream their output as it is written, start a process instead.
     *
     * @param sandboxId Sandbox ID.
     * @param command Shell command to run.
     * @param timeout Seconds after which the command and everything it started are killed, with exit code 124. Defaults to 60, at most 300.
     * @return [io.appwrite.models.SandboxExecution]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createExecution(
        sandboxId: String,
        command: String,
        timeout: Long? = null,
    ): io.appwrite.models.SandboxExecution {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/executions"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "command" to command,
            "timeout" to timeout,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxExecution = {
            io.appwrite.models.SandboxExecution.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxExecution::class.java,
            converter,
        )
    }

    /**
     * List the files and directories in a directory of a sandbox's workspace.
     *
     * @param sandboxId Sandbox ID.
     * @param path Directory path, relative to the workspace. Defaults to the workspace itself.
     * @return [io.appwrite.models.SandboxFileList]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun listFiles(
        sandboxId: String,
        path: String? = null,
    ): io.appwrite.models.SandboxFileList {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/files"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "path" to path,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxFileList = {
            io.appwrite.models.SandboxFileList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxFileList::class.java,
            converter,
        )
    }

    /**
     * Upload a file into a sandbox's workspace, creating its parent directories and replacing a file already at the path. Files are limited to 5 MB; for larger files, download them from inside the sandbox with an execution.
     *
     * @param sandboxId Sandbox ID.
     * @param path File path, relative to the workspace.
     * @param file Binary file, at most 5 MB. Appwrite SDKs provide helpers to handle file input. [Learn about file input](https://appwrite.io/docs/products/storage/upload-download#input-file).
     * @return [io.appwrite.models.SandboxFile]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createFile(
        sandboxId: String,
        path: String,
        file: InputFile,
        onProgress: ((UploadProgress) -> Unit)? = null
    ): io.appwrite.models.SandboxFile {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/files"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "path" to path,
            "file" to file,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "multipart/form-data",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxFile = {
            io.appwrite.models.SandboxFile.from(map = it as Map<String, Any>)
        }
        val idParamName: String? = null
        val paramName = "file"
        return client.chunkedUpload(
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxFile::class.java,
            converter,
            paramName = paramName,
            idParamName = idParamName,
            onProgress = onProgress,
            method = "POST",
        )
    }

    /**
     * Delete a file from a sandbox's workspace. A directory is deleted with everything in it.
     *
     * @param sandboxId Sandbox ID.
     * @param path File or directory path, relative to the workspace. The workspace itself cannot be deleted.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteFile(
        sandboxId: String,
        path: String,
    ): Any {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/files"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "path" to path,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Download a file from a sandbox's workspace. Files are limited to 50 MB; for larger files, upload them from inside the sandbox with an execution.
     *
     * @param sandboxId Sandbox ID.
     * @param path File path, relative to the workspace.
     * @return [ByteArray]
     */
    @Throws(AppwriteException::class)
    suspend fun getFileDownload(
        sandboxId: String,
        path: String,
    ): ByteArray {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/files/download"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "path" to path,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "*/*",
        )
        return client.call(
            "GET",
            apiPath,
            headers = apiHeaders,
            params = apiParams,
            responseType = ByteArray::class.java
        )
    }

    /**
     * Create a new sandbox from the files of an existing one, and wait until it is ready. The fork starts with every file the source sandbox has at the moment of the call, including packages installed anywhere in it, and runs with the same size, timeouts and variables. From then on the two are independent: changes in one never reach the other. A running source keeps running: its files are saved first, which pauses new requests to it for a moment. A stopped source is forked from the files it saved when it stopped. Running processes are not copied, and the fork gets its own URL and preview URLs.
     *
     * @param sandboxId ID of the sandbox to fork.
     * @param forkId ID of the new sandbox. Choose a custom ID or generate a random ID with `ID.unique()`. Valid chars are a-z, A-Z, 0-9, period, hyphen, and underscore. Can't start with a special char. Max length is 36 chars.
     * @return [io.appwrite.models.Sandbox]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createFork(
        sandboxId: String,
        forkId: String? = null,
    ): io.appwrite.models.Sandbox {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/forks"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "forkId" to forkId,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Sandbox = {
            io.appwrite.models.Sandbox.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Sandbox::class.java,
            converter,
        )
    }

    /**
     * List a sandbox's ports: those something listens on, such as a dev server, and those exposed to the internet, each exposed one with its public URL. Nothing has to be declared: a server shows up as soon as it listens. A port is reachable from the internet only once it is exposed. Like an execution, this answers 409 while another execution runs.
     *
     * @param sandboxId Sandbox ID.
     * @return [io.appwrite.models.SandboxPortList]
     */
    @Throws(AppwriteException::class)
    suspend fun listPorts(
        sandboxId: String,
    ): io.appwrite.models.SandboxPortList {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/ports"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxPortList = {
            io.appwrite.models.SandboxPortList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxPortList::class.java,
            converter,
        )
    }

    /**
     * Expose a port of a sandbox to the internet, such as a dev server's. The port gets its own public URL, which anyone can open, and which reaches only this port. A sandbox's ports are closed until exposed. Nothing has to listen on the port yet, and the URL stays the same while the sandbox is stopped and started again. Delete the port to close it.
     *
     * @param sandboxId Sandbox ID.
     * @param port TCP port to expose.
     * @return [io.appwrite.models.SandboxPort]
     */
    @Throws(AppwriteException::class)
    suspend fun createPort(
        sandboxId: String,
        port: Long,
    ): io.appwrite.models.SandboxPort {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/ports"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "port" to port,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxPort = {
            io.appwrite.models.SandboxPort.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxPort::class.java,
            converter,
        )
    }

    /**
     * Close an exposed port of a sandbox. Its URL stops working within seconds and is never handed out again: exposing the port again gives it a new URL. Whatever listens on the port keeps running inside the sandbox.
     *
     * @param sandboxId Sandbox ID.
     * @param port Exposed TCP port.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deletePort(
        sandboxId: String,
        port: Long,
    ): Any {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/ports/{port}"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
            .replace("{port}", Client.encodePath(port))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * List the processes of a sandbox, running and exited. A sandbox keeps up to 32: the oldest exited ones are dropped to make room for new ones.
     *
     * @param sandboxId Sandbox ID.
     * @return [io.appwrite.models.SandboxProcessList]
     */
    @Throws(AppwriteException::class)
    suspend fun listProcesses(
        sandboxId: String,
    ): io.appwrite.models.SandboxProcessList {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/processes"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxProcessList = {
            io.appwrite.models.SandboxProcessList.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxProcessList::class.java,
            converter,
        )
    }

    /**
     * Start a process in a sandbox that runs in the background, alongside executions and other processes: a dev server, a watcher, a long build. Read what it writes with get process output, send it input, and delete it to stop it.
     *
     * Set `pty` to run it on a terminal of `cols` by `rows`. Without a `command`, a terminal runs an interactive shell: type into it with create process input, draw its screen from get process output, and resize it with update process size.
     *
     * @param sandboxId Sandbox ID.
     * @param command Shell command to run. Required unless `pty` is set, where it defaults to an interactive shell.
     * @param pty Run the process on a terminal. Defaults to false.
     * @param cols Terminal width in columns. Defaults to 80.
     * @param rows Terminal height in rows. Defaults to 24.
     * @return [io.appwrite.models.SandboxProcess]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun createProcess(
        sandboxId: String,
        command: String? = null,
        pty: Boolean? = null,
        cols: Long? = null,
        rows: Long? = null,
    ): io.appwrite.models.SandboxProcess {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/processes"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "command" to command,
            "pty" to pty,
            "cols" to cols,
            "rows" to rows,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxProcess = {
            io.appwrite.models.SandboxProcess.from(map = it as Map<String, Any>)
        }
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxProcess::class.java,
            converter,
        )
    }

    /**
     * Get a process of a sandbox, including whether it is still running and its exit code once it has exited.
     *
     * @param sandboxId Sandbox ID.
     * @param processId Process ID.
     * @return [io.appwrite.models.SandboxProcess]
     */
    @Throws(AppwriteException::class)
    suspend fun getProcess(
        sandboxId: String,
        processId: String,
    ): io.appwrite.models.SandboxProcess {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        if (processId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"processId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/processes/{processId}"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
            .replace("{processId}", Client.encodePath(processId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxProcess = {
            io.appwrite.models.SandboxProcess.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxProcess::class.java,
            converter,
        )
    }

    /**
     * Delete a process from a sandbox. A running process is killed first, together with everything it started. Its output can no longer be read afterwards.
     *
     * @param sandboxId Sandbox ID.
     * @param processId Process ID.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun deleteProcess(
        sandboxId: String,
        processId: String,
    ): Any {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        if (processId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"processId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/processes/{processId}"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
            .replace("{processId}", Client.encodePath(processId))
        )
        val apiParams = mutableMapOf<String, Any?>()
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "DELETE",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Send input to a running process: written to its stdin, or typed into its terminal, where control characters such as `\u0003` for Ctrl+C reach it as keystrokes. Include the newline to submit a line.
     *
     * @param sandboxId Sandbox ID.
     * @param processId Process ID.
     * @param data Input to send.
     * @return [Any]
     */
    @Throws(AppwriteException::class)
    suspend fun createProcessInput(
        sandboxId: String,
        processId: String,
        data: String,
    ): Any {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        if (processId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"processId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/processes/{processId}/input"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
            .replace("{processId}", Client.encodePath(processId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "data" to data,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        return client.call(
            "POST",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = Any::class.java,
        )
    }

    /**
     * Read what a process has written since `offset`, stdout and stderr together in the order written. With `wait`, the request waits up to that many seconds for output when there is none yet, so calling it in a loop from `nextOffset` streams the output as it is written. Once `running` is false and `data` is empty, everything has been read.
     *
     * @param sandboxId Sandbox ID.
     * @param processId Process ID.
     * @param offset Byte offset to read from: 0, or the `nextOffset` of the previous read. Defaults to 0.
     * @param wait Seconds to wait for output when there is none at `offset` yet. Defaults to 0, at most 30.
     * @return [io.appwrite.models.SandboxProcessOutput]
     */
    @JvmOverloads
    @Throws(AppwriteException::class)
    suspend fun getProcessOutput(
        sandboxId: String,
        processId: String,
        offset: Long? = null,
        wait: Long? = null,
    ): io.appwrite.models.SandboxProcessOutput {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        if (processId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"processId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/processes/{processId}/output"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
            .replace("{processId}", Client.encodePath(processId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "offset" to offset,
            "wait" to wait,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxProcessOutput = {
            io.appwrite.models.SandboxProcessOutput.from(map = it as Map<String, Any>)
        }
        return client.call(
            "GET",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxProcessOutput::class.java,
            converter,
        )
    }

    /**
     * Resize the terminal of a running process, for example when the window showing it is resized. Programs running on it are told of the new size.
     *
     * @param sandboxId Sandbox ID.
     * @param processId Process ID.
     * @param cols Terminal width in columns.
     * @param rows Terminal height in rows.
     * @return [io.appwrite.models.SandboxProcess]
     */
    @Throws(AppwriteException::class)
    suspend fun updateProcessSize(
        sandboxId: String,
        processId: String,
        cols: Long,
        rows: Long,
    ): io.appwrite.models.SandboxProcess {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        if (processId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"processId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/processes/{processId}/size"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
            .replace("{processId}", Client.encodePath(processId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "cols" to cols,
            "rows" to rows,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.SandboxProcess = {
            io.appwrite.models.SandboxProcess.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.SandboxProcess::class.java,
            converter,
        )
    }

    /**
     * Stop or start a sandbox. Stopping saves every file in the sandbox, including packages installed anywhere in it, then frees its compute. A stop answers at once with the sandbox `stopping`, and it becomes `stopped` when its files are saved; it cannot be started again until then. If the save fails, the sandbox keeps running and returns to `ready`. A stopped sandbox does not count toward your plan's running sandboxes. Starting brings it back with its files, variables and preview URLs, at a new sandbox URL. Running processes do not survive a stop. A stopped sandbox also starts by itself on the next call that runs a command, starts a process or works on its files. Calls on an existing process, and listing processes or ports, never start it: a stopped sandbox has no processes and no listening ports.
     *
     * @param sandboxId Sandbox ID.
     * @param status Status to move the sandbox to: `stopped` to stop it, `ready` to start it.
     * @return [io.appwrite.models.Sandbox]
     */
    @Throws(AppwriteException::class)
    suspend fun updateStatus(
        sandboxId: String,
        status: String,
    ): io.appwrite.models.Sandbox {
        if (sandboxId.isEmpty()) {
            throw AppwriteException("Missing required parameter: \"sandboxId\"")
        }
        val apiPath = ("/sandboxes/{sandboxId}/status"
            .replace("{sandboxId}", Client.encodePath(sandboxId))
        )
        val apiParams = mutableMapOf<String, Any?>(
            "status" to status,
        )
        val apiHeaders = mutableMapOf<String, String>(
            "X-Appwrite-Project" to client.config["project"].orEmpty(),
            "content-type" to "application/json",
            "accept" to "application/json",
        )
        val converter: (Any) -> io.appwrite.models.Sandbox = {
            io.appwrite.models.Sandbox.from(map = it as Map<String, Any>)
        }
        return client.call(
            "PATCH",
            apiPath,
            apiHeaders,
            apiParams,
            responseType = io.appwrite.models.Sandbox::class.java,
            converter,
        )
    }
}
